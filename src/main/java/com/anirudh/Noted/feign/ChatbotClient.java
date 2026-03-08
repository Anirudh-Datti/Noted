package com.anirudh.Noted.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.anirudh.Noted.model.dto.ChatMessage;
import com.anirudh.Noted.model.dto.ChatNote;
import com.anirudh.Noted.model.dto.SummaryRequest;

@Component
@FeignClient(name = "CHATBOT-SERVICE")
public interface ChatbotClient {

    @PostMapping("/ingest")
    String ingestNote(@RequestBody ChatNote note);

    @PostMapping("/sendMessage") 
    String sendMessage(@RequestBody ChatMessage chatMessage);

    @PostMapping("/summarize")
    String summarize(@RequestBody SummaryRequest request);
}