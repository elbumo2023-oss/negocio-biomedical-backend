package com.example.negocio_backend.Controllers;

import com.example.negocio_backend.Entities.Message;
import com.example.negocio_backend.Services.Interfaces.MessageService;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatWebSocketController {

    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(Message message) {

        // 1. Guardar mensaje en BD
        Message saved = messageService.saveMessage(message);

        // 2. Obtener receptor
        Long receiverId = saved.getReceiver().getId();

        // 3. Enviar mensaje SOLO al receptor
        messagingTemplate.convertAndSend(
                "/topic/messages/" + receiverId,
                saved
        );
    }
}