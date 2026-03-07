package com.anirudh.Noted.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.anirudh.Noted.model.dto.ChatNote;

@Component
@FeignClient(name = "CHATBOT-SERVICE")
public interface ChatbotClient {

    @PostMapping("/ingest")
    String ingestNote(@RequestBody ChatNote note);
}