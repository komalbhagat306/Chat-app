package com.example.ChatbotMessage.service;
import com.example.ChatbotMessage.model.Message;
import com.example.ChatbotMessage.repo.MessageRepo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final MessageRepo messageRepository;

    public Message saveMessage(Message message){
        return messageRepository.save(message);
    }
}