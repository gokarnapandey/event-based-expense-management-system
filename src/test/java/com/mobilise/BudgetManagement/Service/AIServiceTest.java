package com.mobilise.BudgetManagement.Service;

import com.mobilise.BudgetManagement.service.AIService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AIServiceTest {

    @Autowired
    private AIService aiService;

    @Test
    public void getJokeTest(){
        var jokes = aiService.getJoke("Politician");
        System.out.println(jokes);
    }


    @Test
    public void whoIs(){
        var details = aiService.whoIs("Rohit Sharma");
        System.out.println(details);
    }


    @Test
    public void getEmbeddings(){
        var embeddings = aiService.getEmbeddings("Hello");
        for(float a: embeddings){
            System.out.println(a);
        }
    }


    @Test
    public void injestDataToVectorStore(){
        aiService.injestDataToVectorStore("Hello World");
    }
}
