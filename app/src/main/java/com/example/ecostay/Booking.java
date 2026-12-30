package com.example.ecostay;

public class Booking {
    public String bookingId;
    public String roomType;
    public String status;

    public Booking() {
        // Required empty constructor for Firebase
    }

    public Booking(String bookingId, String roomType, String status) {
        this.bookingId = bookingId;
        this.roomType = roomType;
        this.status = status;
    }
}
