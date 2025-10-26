package com.example.negocio_backend.Services.Interfaces;

import com.example.negocio_backend.Entities.Message;
import com.example.negocio_backend.Entities.User;

import java.util.List;

public interface MessageService {
    Message saveMessage(Message message);
    List<Message> getChat(User user, User admin);
}
