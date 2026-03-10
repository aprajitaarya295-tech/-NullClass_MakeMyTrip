package com.makemytrip.services;

import org.springframework.stereotype.Service;

@Service
public class RefundService {

    public double calculateRefund(double price, long hoursBeforeTravel){

        if(hoursBeforeTravel >= 24){
            return price;
        }

        return price * 0.5;
    }
}