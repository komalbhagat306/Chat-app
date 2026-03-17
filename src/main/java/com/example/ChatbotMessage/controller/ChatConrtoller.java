package com.example.ChatbotMessage.controller;
import com.example.ChatbotMessage.service.ChatService;
import com.example.ChatbotMessage.model.Message;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatConrtoller {

       private final ChatService chatService;

       @MessageMapping("/sendMessage")
       @SendTo("/topic/messages")
       public Message sendMessage(Message message) {

              chatService.saveMessage(message);

              return message;
       }
}