package com.tomcui.portfolioV2.controller;

import com.tomcui.portfolioV2.dto.ChatRequest;
import com.tomcui.portfolioV2.dto.ChatResponse;
import com.tomcui.portfolioV2.service.AiChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiChatService aiChatService;

    public AiController(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        String reply = aiChatService.chat(request.message());
        return ResponseEntity.ok(new ChatResponse(reply));
    }
}
