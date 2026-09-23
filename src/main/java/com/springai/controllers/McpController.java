package com.springai.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class McpController {

    private final ChatClient chatClient;

    public McpController(ChatClient.Builder builder, ToolCallbackProvider mcpTools) {
        this.chatClient = builder
                            .defaultTools(mcpTools)
                            .build();
    }

    @GetMapping("/ask-mcp")
    public String ask(@RequestParam String question) {
        return chatClient
                .prompt(question)
                .call()
                .content();
    }
}
