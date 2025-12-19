package com.example.service;

import com.example.dto.ChangeMessage;
import com.example.entity.Telecast;
import com.example.repository.TelecastRepository;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

import jakarta.jms.Topic;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TelecastService
{
    private final TelecastRepository repository;
    private final JmsTemplate jmsTemplate;
    private final Topic changesTopic;

    public TelecastService(TelecastRepository repository, JmsTemplate jmsTemplate, Topic changesTopic)
    {
        this.repository = repository;
        this.jmsTemplate = jmsTemplate;
        this.changesTopic = changesTopic;
    }

    public List<Telecast> findAll() {
        return repository.findAll();
    }

    public Telecast findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Telecast not found"));
    }

    public Telecast create(Telecast telecast)
    {
        Telecast saved = repository.save(telecast);
        String masterId = telecast.getMaster() != null ? telecast.getMaster().getId().toString() : "none";
        sendChangeMessage("INSERT", saved.getId(), "New telecast: " + telecast.getName() + ", duration: " + telecast.getDuration() + ", master ID: " + masterId);
        return saved;
    }

    public Telecast update(Long id, Telecast updated)
    {
        Telecast existing = repository.findById(id).orElseThrow();
        String changes = "Old name: " + existing.getName() + ", New name: " + updated.getName() +
                "; Old duration: " + existing.getDuration() + ", New duration: " + updated.getDuration();
        existing.setName(updated.getName());
        existing.setDuration(updated.getDuration());
        existing.setMaster(updated.getMaster());
        Telecast saved = repository.save(existing);
        sendChangeMessage("UPDATE", id, changes);
        return saved;
    }

    public void delete(Long id)
    {
        repository.deleteById(id);
        sendChangeMessage("DELETE", id, "Deleted");
    }

    private void sendChangeMessage(String type, Long id, String changes)
    {
        ChangeMessage message = new ChangeMessage();
        message.setChangeType(type);
        message.setEntityClass(Telecast.class.getSimpleName());
        message.setEntityId(id);
        message.setChanges(changes + " at " + LocalDateTime.now());
        jmsTemplate.convertAndSend(changesTopic, message);
    }
}
