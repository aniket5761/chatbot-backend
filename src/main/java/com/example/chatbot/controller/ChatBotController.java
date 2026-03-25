package com.example.chatbot.controller;

import com.example.chatbot.service.ChatBotService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class ChatBotController {
    private final ChatBotService chatBotService;
    private static final Logger logger = LoggerFactory.getLogger(ChatBotController.class);

    @PostMapping("/webhook")
    public String webhook(@RequestBody Map<String,String> body){
        String message = body.get("message");
        logger.info("Received message: {}", message);

        String reply = chatBotService.sendMessage(message);
        logger.info("Reply sent: {}", reply);
        return reply;
    }
}
