package com.example.negocio_backend.Services.Implementations;

import com.example.negocio_backend.Entities.Message;
import com.example.negocio_backend.Entities.User;
import com.example.negocio_backend.Repositories.MessageRepository;
import com.example.negocio_backend.Repositories.UserRepository;
import com.example.negocio_backend.Services.Interfaces.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageRepository messageRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public Message saveMessage(Message message) {
        User sender = userRepository.findById(message.getSender().getId())
                .orElseThrow(() -> new IllegalArgumentException("El remitente no existe"));
        User receiver = userRepository.findById(message.getReceiver().getId())
                .orElseThrow(() -> new IllegalArgumentException("El receptor no existe"));

        boolean senderIsAdmin = sender.getRoles().stream()
                .anyMatch(r -> r.getName().equals("ROLE_ADMIN"));
        boolean receiverIsAdmin = receiver.getRoles().stream()
                .anyMatch(r -> r.getName().equals("ROLE_ADMIN"));


        if (senderIsAdmin == receiverIsAdmin) {
            // Ambos son admin o ambos son usuarios → no permitido
            throw new IllegalArgumentException("Solo se permite comunicación entre usuarios y administradores.");
        }

        message.setSender(sender);
        message.setReceiver(receiver);
        message.setLocalDateTime(LocalDateTime.now());

        return messageRepository.save(message);
    }

    @Override
    public List<Message> getChat(User user, User admin) {
        return  messageRepository.findMessagesBetween(user.getId(), admin.getId());
    }
}
