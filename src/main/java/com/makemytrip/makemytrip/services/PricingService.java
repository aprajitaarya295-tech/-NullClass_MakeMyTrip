package com.makemytrip.services;

import org.springframework.stereotype.Service;

@Service
public class PricingService {

    public double calculatePrice(double basePrice, int remainingSeats, boolean weekend){

        double price = basePrice;

        if(weekend){
            price += basePrice * 0.10;
        }

        if(remainingSeats < 20){
            price += basePrice * 0.30;
        }

        return price;
    }
}
