package com.hotelmanagement;

import java.util.Date;
import java.util.List;

/**
 * The Main class demonstrates the Hotel Management System.
 * It creates sample data and performs operations to show the functionality.
 */
public class Main {
    public static void main(String[] args) {
        HotelManager manager = new HotelManager();

        // Create sample rooms
        Room standardRoom = new StandardRoom(101, 100.0, true);
        Room luxuryRoom = new LuxuryRoom(201, 200.0, true);

        manager.addRoom(standardRoom);
        manager.addRoom(luxuryRoom);

        // Create sample guest
        Guest guest = new Guest(1, "John Doe", "john@example.com", "123-456-7890", new Date());
        manager.registerGuest(guest);

        // Make a reservation
        Reservation reservation = new Reservation(1, guest, standardRoom, new Date(), new Date(System.currentTimeMillis() + 86400000)); // 1 day later
        manager.makeReservation(reservation);

        // Display available rooms
        List<Room> availableRooms = manager.getAvailableRooms();
        System.out.println("Available Rooms:");
        for (Room room : availableRooms) {
            System.out.println(room.getDescription());
        }

        // Display reservations
        List<Reservation> reservations = manager.getAllReservations();
        System.out.println("Reservations:");
        for (Reservation res : reservations) {
            System.out.println(res);
        }

        manager.close();
    }
}