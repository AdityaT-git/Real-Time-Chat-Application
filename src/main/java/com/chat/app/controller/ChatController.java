package com.chat.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.chat.app.model.ChatMessage;
import com.chat.app.repository.ChatMessageRepository;

@Controller
public class ChatController {
	
	@Autowired
    private ChatMessageRepository messageRepository;

	// /app/sendMessage
	@MessageMapping("/sendMessage")
	@SendTo("/topic/messages")
	public ChatMessage sendMessage(@Payload ChatMessage message) {
		 messageRepository.save(message); // Save to PostgreSQL
		return message;
	}
	
	  // ✅ Handles HTTP GET request for old messages
    @GetMapping("/messages")
    @ResponseBody
    public List<ChatMessage> getMessages() {
        return messageRepository.findAll();
    }

	@GetMapping("/chat")
	public String chat() {
		return "chat";
	}
}
