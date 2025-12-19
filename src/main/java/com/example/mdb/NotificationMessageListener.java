package com.example.mdb;

import com.example.dto.ChangeMessage;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class NotificationMessageListener
{
    private final JavaMailSender mailSender;

    public NotificationMessageListener(JavaMailSender mailSender)
    {
        this.mailSender = mailSender;
    }

    @JmsListener(destination = "changes.topic")
    public void onMessage(ChangeMessage message)
    {
        if (!"UPDATE".equals(message.getChangeType()))
        {
            return;  // Только UPDATE
        }
        boolean send = false;
        if ("Master".equals(message.getEntityClass()))
        {
            int newExperience = extractExperience(message.getChanges());
            if (newExperience > 10)
            {
                send = true;
            }
        }
        else if ("Telecast".equals(message.getEntityClass()))
        {
            int newDuration = extractDuration(message.getChanges());
            if (newDuration > 60) {
                send = true;
            }
        }

        if (message.getChanges().contains("important"))
        {
            send = true;
        }

        if (send)
        {
            sendEmail(message);
        }
    }

    private int extractExperience(String changes)
    {
        // Парсинг примера: "Old experience: 5, New experience: 15"
        String newExpStr = changes.split("New experience: ")[1].split(";")[0];
        return Integer.parseInt(newExpStr);
    }

    private int extractDuration(String changes)
    {
        // Аналогично для duration
        String newDurStr = changes.split("New duration: ")[1].split(";")[0];
        return Integer.parseInt(newDurStr);
    }

    private void sendEmail(ChangeMessage message)
    {
        SimpleMailMessage email = new SimpleMailMessage();
        email.setTo("admin@example.com");  // Укажите реальные адреса
        email.setSubject("Изменение в системе");
        email.setText("Изменение: " + message.getChangeType() + " в " + message.getEntityClass() +
                " ID: " + message.getEntityId() + ". Детали: " + message.getChanges());
        mailSender.send(email);
    }
}
