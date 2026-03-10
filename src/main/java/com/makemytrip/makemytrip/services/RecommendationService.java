package com.makemytrip.services;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationService {

    public List<String> recommendDestinations(){

        return List.of(
                "Goa",
                "Bali",
                "Maldives"
        );
    }
}
