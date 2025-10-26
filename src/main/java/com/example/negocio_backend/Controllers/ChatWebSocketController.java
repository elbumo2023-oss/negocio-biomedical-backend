package com.example.negocio_backend.Controllers;

import com.example.negocio_backend.Entities.Message;
import com.example.negocio_backend.Services.Interfaces.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;


@Controller
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:80",
        "http://179.49.34.37:5173"})
public class ChatWebSocketController {
    private final MessageService messageService;

    @MessageMapping("/chat.sendMessage")
    @SendTo("/topic/messages")
    public Message sendMessage(Message message) {
        return messageService.saveMessage(message);
    }
}
