package com.shubham.book_recommender.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class AiService {

    // We don't need EmbeddingModel anymore for Simulation Mode
    
    public List<Double> generateEmbedding(String text) {
        // SIMULATION MODE: Generate a fake vector of 768 dimensions
        // (This mimics what real AI does, allowing your database to save the record)
        List<Double> vector = new ArrayList<>();
        Random random = new Random();
        
        for (int i = 0; i < 768; i++) {
            vector.add(random.nextDouble());
        }
        
        return vector;
    }
}