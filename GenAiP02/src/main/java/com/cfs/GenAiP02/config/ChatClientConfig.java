package com.cfs.GenAiP02.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {


    @Bean("opneAichatClient")
    ChatClient opneAichatClient(OpenAiChatModel openAiChatModel)
    {
        return ChatClient.create(openAiChatModel);
    }

    @Bean("geminichatClient")
    ChatClient geminichatClient(GoogleGenAiChatModel googleGenAiChatModel)
    {
        return ChatClient.create(googleGenAiChatModel);
    }
}
