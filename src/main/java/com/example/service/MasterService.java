package com.example.service;

import com.example.dto.ChangeMessage;
import com.example.entity.Master;
import com.example.repository.MasterRepository;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

import jakarta.jms.Topic;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MasterService
{
    private final MasterRepository repository;
    private final JmsTemplate jmsTemplate;
    private final Topic changesTopic;

    public MasterService(MasterRepository repository, JmsTemplate jmsTemplate, Topic changesTopic)
    {
        this.repository = repository;
        this.jmsTemplate = jmsTemplate;
        this.changesTopic = changesTopic;
    }

    public Master create(Master master)
    {
        Master saved = repository.save(master);
        sendChangeMessage("INSERT", saved.getId(), "New master: " + master.getName() + ", experience: " + master.getExperience());
        return saved;
    }

    public Master update(Long id, Master updated)
    {
        Master existing = repository.findById(id).orElseThrow();
        String changes = "Old name: " + existing.getName() + ", New name: " + updated.getName() +
                "; Old experience: " + existing.getExperience() + ", New experience: " + updated.getExperience();
        existing.setName(updated.getName());
        existing.setExperience(updated.getExperience());
        Master saved = repository.save(existing);
        sendChangeMessage("UPDATE", id, changes);
        return saved;
    }

    public List<Master> findAll() {
        return repository.findAll();
    }

    public Master findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Master not found"));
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
        message.setEntityClass(Master.class.getSimpleName());
        message.setEntityId(id);
        message.setChanges(changes + " at " + LocalDateTime.now());
        jmsTemplate.convertAndSend(changesTopic, message);
    }
}
