package com.makemytrip.controllers;

import com.makemytrip.services.PricingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pricing")
public class PricingController {

    private final PricingService pricingService;

    public PricingController(PricingService pricingService){
        this.pricingService = pricingService;
    }

    @GetMapping("/{flightId}")
    public double getPrice(){

        double basePrice = 5000;
        int remainingSeats = 15;
        boolean weekend = true;

        return pricingService.calculatePrice(basePrice, remainingSeats, weekend);
    }
}
