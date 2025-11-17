package com.example.negocio_backend.Controllers;

import com.example.negocio_backend.Entities.Message;
import com.example.negocio_backend.Entities.User;
import com.example.negocio_backend.Repositories.UserRepository;
import com.example.negocio_backend.Services.Interfaces.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = {"http://localhost:80",
        "http://179.49.34.37:5173", "http://localhost:5173"})
public class MessageController {

    @Autowired
    private MessageService messageService;
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/{senderId}/{adminId}")
    public ResponseEntity<List<Message>> getChat(
            @PathVariable Long senderId,
            @PathVariable Long adminId) {
        User user1 = userRepository.findById(senderId).orElseThrow();
        User user2 = userRepository.findById(adminId).orElseThrow();
        return ResponseEntity.ok(messageService.getChat(user1, user2));
    }

    @PostMapping
    public ResponseEntity<Message> sendMessage(@RequestBody Message message) {
        return ResponseEntity.ok(messageService.saveMessage(message));
    }

}
