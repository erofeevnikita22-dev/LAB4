package com.example.mdb;

import com.example.dto.ChangeMessage;
import com.example.entity.LogEntry;
import com.example.repository.LogEntryRepository;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class LoggingMessageListener
{
    private final LogEntryRepository repository;

    public LoggingMessageListener(LogEntryRepository repository)
    {
        this.repository = repository;
    }

    @JmsListener(destination = "changes.topic")
    public void onMessage(ChangeMessage message)
    {
        if (message == null || message.getChangeType() == null)
        {
            return;  // Игнор некорректных сообщений
        }

        LogEntry log = new LogEntry();
        log.setChangeType(message.getChangeType());
        log.setEntityClass(message.getEntityClass());
        log.setEntityId(message.getEntityId());
        log.setChanges(message.getChanges());

        // Извлекаем timestamp из changes (примерно)
        String[] parts = message.getChanges().split(" at ");
        log.setChanges(parts[0]);
        log.setTimestamp(parts.length > 1 ? parts[1] : "");
        repository.save(log);
    }
}
