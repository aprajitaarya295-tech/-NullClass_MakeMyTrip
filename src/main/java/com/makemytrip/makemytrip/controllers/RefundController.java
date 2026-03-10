package com.makemytrip.controllers;

import com.makemytrip.services.RefundService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/refunds")
public class RefundController {

    private final RefundService refundService;

    public RefundController(RefundService refundService){
        this.refundService = refundService;
    }

    @GetMapping("/{bookingId}")
    public String getRefundStatus(@PathVariable Long bookingId){
        return "Refund for booking " + bookingId + " is Processing";
    }
}