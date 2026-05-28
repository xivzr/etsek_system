package com.WS101.etsek_system.controller;

import com.WS101.etsek_system.model.Message;
import com.WS101.etsek_system.service.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin("*")

public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public Message sendMessage(@RequestBody Message message) {
        return chatService.sendMessage(message);
    }

    @GetMapping
    public List<Message> getMessages() {
        return chatService.getMessages();
    }
}