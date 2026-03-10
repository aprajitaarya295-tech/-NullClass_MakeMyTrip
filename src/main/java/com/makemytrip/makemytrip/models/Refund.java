package com.makemytrip.models;

import jakarta.persistence.*;

@Entity
public class Refund {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long bookingId;

    private double refundAmount;

    private String status;

    public Refund(){}

    public Long getId() {
        return id;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public double getRefundAmount() {
        return refundAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public void setRefundAmount(double refundAmount) {
        this.refundAmount = refundAmount;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}