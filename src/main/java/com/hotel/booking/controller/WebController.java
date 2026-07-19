package com.hotel.booking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class WebController {

    public static List<Reservation> reservationList = new ArrayList<>();
    
    public static List<Room> roomList = Arrays.asList(
        new Room("101", "SINGLE", "Wi-Fi, AC, TV", "2000"),
        new Room("201", "DOUBLE", "Wi-Fi, AC, Mini-bar", "2400"),
        new Room("301", "DELUXE", "Wi-Fi, AC, Bathtub", "2800"),
        new Room("401", "SUITE", "Lounge, Bathtub, Wi-Fi", "3200")
    );

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("rooms", roomList);
        return "index";
    }

    @GetMapping("/reserve")
    public String reservePage() { return "reserve"; }

    @PostMapping("/search")
    public String searchRooms(@RequestParam String checkIn, @RequestParam String checkOut, Model model) {
        model.addAttribute("checkInDate", checkIn);
        model.addAttribute("checkOutDate", checkOut);
        return "reserve"; 
    }

    @PostMapping("/book")
    public String confirmBooking(
            @RequestParam String guestName, @RequestParam String contactDetails, 
            @RequestParam String idProof, @RequestParam String roomId,
            @RequestParam String checkIn, @RequestParam String checkOut) {
        
        String newBookingId = "#" + (1000 + reservationList.size() + 1);
        String roomDetails = "101 - SINGLE";
        if(roomId.equals("201")) roomDetails = "201 - DOUBLE";
        else if(roomId.equals("301")) roomDetails = "301 - DELUXE";
        else if(roomId.equals("401")) roomDetails = "401 - SUITE";

        Reservation newRes = new Reservation(newBookingId, guestName, contactDetails, idProof, roomDetails, checkIn, checkOut, "Confirmed");
        reservationList.add(newRes);
        return "redirect:/reservations";
    }

    @GetMapping("/reservations")
    public String reservationsPage(Model model) {
        model.addAttribute("reservations", reservationList);
        return "reservations";
    }

    @GetMapping("/manage")
    public String managePage() { return "manage"; }

    @PostMapping("/manage/checkin")
    public String checkInGuest(@RequestParam String bookingId, Model model) {
        for (Reservation res : reservationList) {
            if (res.getBookingId().equalsIgnoreCase(bookingId)) {
                res.setStatus("Checked-In");
                model.addAttribute("checkInSuccess", "Guest successfully checked in!");
                return "manage";
            }
        }
        model.addAttribute("error", "Booking ID not found!");
        return "manage";
    }

    // 🔴 বিল জেনারেট করার লজিক (Updated)
    @PostMapping("/manage/checkout")
    public String checkOutGuest(@RequestParam String bookingId, Model model) {
        Reservation foundRes = null;
        for (Reservation res : reservationList) {
            if (res.getBookingId().equalsIgnoreCase(bookingId)) {
                res.setStatus("Checked-Out");
                foundRes = res;
                break;
            }
        }

        if (foundRes != null) {
            long nights = 1;
            try {
                LocalDate in = LocalDate.parse(foundRes.getCheckIn());
                LocalDate out = LocalDate.parse(foundRes.getCheckOut());
                nights = ChronoUnit.DAYS.between(in, out);
                if (nights <= 0) nights = 1;
            } catch (Exception e) {}

            int rate = 2000;
            if (foundRes.getRoomDetails().contains("201")) rate = 2400;
            else if (foundRes.getRoomDetails().contains("301")) rate = 2800;
            else if (foundRes.getRoomDetails().contains("401")) rate = 3200;

            long roomCharge = nights * rate;
            long tax = (long) (roomCharge * 0.10); // 10% Tax
            long total = roomCharge + tax;

            model.addAttribute("bill", foundRes);
            model.addAttribute("nights", nights);
            model.addAttribute("rate", rate);
            model.addAttribute("roomCharge", roomCharge);
            model.addAttribute("tax", tax);
            model.addAttribute("total", total);
            model.addAttribute("checkoutSuccess", "✓ Check-out complete. Bill generated.");
        } else {
            model.addAttribute("error", "Booking ID not found!");
        }
        return "manage";
    }

    // --- মডেল ক্লাসগুলো (আগের মতোই থাকবে) ---
    public static class Room {
        private String number; private String type; private String amenities; private String price;
        public Room(String number, String type, String amenities, String price) { this.number = number; this.type = type; this.amenities = amenities; this.price = price; }
        public String getNumber() { return number; } public String getType() { return type; } public String getAmenities() { return amenities; } public String getPrice() { return price; }
    }

    public static class Reservation {
        private String bookingId; private String guestName; private String contactDetails; private String idProof; private String roomDetails; private String checkIn; private String checkOut; private String status;
        public Reservation(String bookingId, String guestName, String contactDetails, String idProof, String roomDetails, String checkIn, String checkOut, String status) { this.bookingId = bookingId; this.guestName = guestName; this.contactDetails = contactDetails; this.idProof = idProof; this.roomDetails = roomDetails; this.checkIn = checkIn; this.checkOut = checkOut; this.status = status; }
        public String getBookingId() { return bookingId; } public String getGuestName() { return guestName; } public String getContactDetails() { return contactDetails; } public String getIdProof() { return idProof; } public String getRoomDetails() { return roomDetails; } public String getCheckIn() { return checkIn; } public String getCheckOut() { return checkOut; } public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }
}