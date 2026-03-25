package com.example.chatbot.service;

import org.springframework.stereotype.Service;

@Service
public class ChatBotService {
    public String sendMessage(String message){

        if(message.equalsIgnoreCase("Hi")) return "Hello";
        else if(message.equalsIgnoreCase("Bye")) return "Goodbye";
        else return "Only understand hi and bye";
    }
}
