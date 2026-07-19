package com.hotel.booking.model;

import java.util.List;

public class Room {
    private String number;
    private String type;
    private int price;
    private String status;
    private int guests;
    private List<String> amenities;

    public Room(String number, String type, int price, String status, int guests, List<String> amenities) {
        this.number = number;
        this.type = type;
        this.price = price;
        this.status = status;
        this.guests = guests;
        this.amenities = amenities;
    }

    public String getNumber() { return number; }
    public String getType() { return type; }
    public int getPrice() { return price; }
    public String getStatus() { return status; }
    public int getGuests() { return guests; }
    public List<String> getAmenities() { return amenities; }
}