package com.mobilise.BudgetManagement.service;


import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AIService {

    private final ChatClient chatClient;
    private final EmbeddingModel embeddingModel;
    private final VectorStore vectorStore;

    public float[] getEmbeddings(String text){
        return embeddingModel.embed(text);
    }

    public void injestDataToVectorStore(String text){
        Document document = new Document(text);
        vectorStore.add(List.of(document));
    }





    public String getJoke(String topic){
        String systemPrompt = """
                you are a sarcastic and poetic joker which should have some rhythm.
                if the topic of the joke is politics then immediately deny to joke on this topic.
                give a joke on the topic : {topic}.
                """;

        PromptTemplate promptTemplate = new PromptTemplate(systemPrompt);

        String prompt = promptTemplate.render(Map.of("topic", topic));

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

    public String whoIs (String name){
        String systemPrompt = """
                Who is {name}?
                """;

        PromptTemplate promptTemplate = new PromptTemplate(systemPrompt);

        String prompt = promptTemplate.render(Map.of("name", name));

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}