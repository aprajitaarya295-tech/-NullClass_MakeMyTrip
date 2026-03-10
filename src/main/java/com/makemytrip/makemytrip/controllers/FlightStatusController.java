package com.makemytrip.controllers;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/flights")
public class FlightStatusController {

    @GetMapping("/status/{flightNumber}")
    public Map<String,String> getFlightStatus(@PathVariable String flightNumber){

        Map<String,String> status = new HashMap<>();

        status.put("flightNumber",flightNumber);
        status.put("status","Delayed");
        status.put("delayReason","Weather conditions");
        status.put("estimatedArrival","21:30");

        return status;
    }
}
