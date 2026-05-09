package com.cfs.GenAiP01.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class OpenAiController {


    private final ChatClient chatClient;

    public OpenAiController(ChatClient.Builder chatClientBuilder) {
        this.chatClient =chatClientBuilder.build();
    }


    @GetMapping("/chat")
    public String chat(@RequestParam("msg") String msg)
    {
        //llm model---> spring ai
        return chatClient.prompt(msg).call().content();
    }
}
