package com.makemytrip.models;

import jakarta.persistence.*;

@Entity
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long flightId;

    private String seatNumber;

    private boolean booked;

    private boolean premium;

    public Seat(){}

    public Long getId() {
        return id;
    }

    public Long getFlightId() {
        return flightId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public boolean isPremium() {
        return premium;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }

    public void setPremium(boolean premium) {
        this.premium = premium;
    }
}