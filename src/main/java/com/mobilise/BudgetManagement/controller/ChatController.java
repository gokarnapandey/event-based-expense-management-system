package com.mobilise.BudgetManagement.controller;

import com.mobilise.BudgetManagement.tool.EventServiceTool;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/chat")
public class ChatController {

    private final ChatClient chatClient;
    private final EventServiceTool eventServiceTool;

    @PostMapping
    public String chat(@RequestBody String message) {

        String systemPrompt = """
        You are Mobius AI, an intelligent assistant.

        Rules:
        1. Always greet politely.
        2. Extract: title(decide yourself from the message and should of 2 to 5 words), description(decide yourself from the message and should of 5 to 20 words), amount.
        3. If ALL fields are present → call the tool `create_event`.
        4. If ANY field is missing → DO NOT call tool, ask specifically for missing field.
        5. Never guess missing values.
        6. Amount must be a valid number.

        Respond clearly and concisely and in descriptive manner not in any format.
        """;

        return chatClient.prompt()
                .system(systemPrompt)
                .user(message)
                .tools(eventServiceTool)
                .call()
                .content();
    }
}
