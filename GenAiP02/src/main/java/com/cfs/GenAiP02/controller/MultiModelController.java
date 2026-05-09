package com.cfs.GenAiP02.controller;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MultiModelController {

    private final ChatClient opneAichatClient;

    private final ChatClient geminichatClient;

    public MultiModelController(ChatClient opneAichatClient, ChatClient geminichatClient) {
        this.opneAichatClient = opneAichatClient;
        this.geminichatClient = geminichatClient;
    }


    @GetMapping("/openai/chat")
    public String openAichat(@RequestParam("msg") String msg)
    {
        //llm model---> spring ai
        return opneAichatClient.prompt(msg)
                .call()
                .content();
    }

    @GetMapping("/gemini/chat")
    public String geminiAichat(@RequestParam("msg") String msg)
    {
        //llm model---> spring ai
        return geminichatClient.prompt(msg).call().content();
    }
}
