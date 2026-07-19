package com.hotel.booking.service;

import com.hotel.booking.model.Room;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class HotelService {
    public List<Room> getAllRooms() {
        return Arrays.asList(
            new Room("101", "SINGLE", 2000, "VACANT", 1, Arrays.asList("Wi-Fi", "AC", "TV")),
            new Room("201", "DOUBLE", 2400, "VACANT", 2, Arrays.asList("Wi-Fi", "AC", "TV", "Mini-bar")),
            new Room("301", "DELUXE", 2800, "VACANT", 3, Arrays.asList("Wi-Fi", "AC", "TV", "Mini-bar", "Bathtub")),
            new Room("401", "SUITE", 3200, "VACANT", 4, Arrays.asList("Wi-Fi", "AC", "TV", "Lounge", "Bathtub"))
        );
    }
}