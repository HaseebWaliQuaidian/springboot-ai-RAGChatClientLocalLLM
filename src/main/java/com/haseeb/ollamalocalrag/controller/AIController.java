package com.haseeb.ollamalocalrag.controller;

import com.haseeb.ollamalocalrag.service.AIService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ollama/ai")
public class AIController {

    private final AIService aiService;
    private final ChatClient chatClient;

    public AIController(AIService aiService, ChatClient chatClient) {
        this.aiService = aiService;
        this.chatClient = chatClient;
    }

    @PostMapping("/response")
    public String getResponse(@RequestParam String query) {
        return chatClient.prompt()
                .advisors(QuestionAnswerAdvisor.builder(aiService.getVectorStore()).build())
                .user(query)
                .call()
                .content();
    }
}
