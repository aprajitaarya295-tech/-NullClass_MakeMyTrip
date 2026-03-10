package com.makemytrip.controllers;

import com.makemytrip.services.RecommendationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService){
        this.recommendationService = recommendationService;
    }

    @GetMapping("/{userId}")
    public List<String> getRecommendations(@PathVariable Long userId){
        return recommendationService.recommendDestinations();
    }
}
