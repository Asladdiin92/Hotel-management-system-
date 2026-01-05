package com.hotelmanagement;

import java.util.Date;

/**
 * The Reservation class represents a reservation in the Hotel Management System.
 * It links a guest to a room for specific dates, demonstrating association in OOP.
 */
public class Reservation {
    private int reservationId;
    private Guest guest;
    private Room room;
    private Date checkInDate;
    private Date checkOutDate;
    private double totalCost;

    /**
     * Default constructor for Reservation.
     */
    public Reservation() {
        this.reservationId = 0;
        this.guest = null;
        this.room = null;
        this.checkInDate = null;
        this.checkOutDate = null;
        this.totalCost = 0.0;
    }

    /**
     * Parameterized constructor for Reservation.
     * @param reservationId The unique ID for the reservation.
     * @param guest The guest making the reservation.
     * @param room The room being reserved.
     * @param checkInDate The check-in date.
     * @param checkOutDate The check-out date.
     */
    public Reservation(int reservationId, Guest guest, Room room, Date checkInDate, Date checkOutDate) {
        this.reservationId = reservationId;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalCost = calculateTotalCost();
    }

    /**
     * Calculates the total cost based on room price and number of nights.
     * @return The total cost.
     */
    private double calculateTotalCost() {
        if (checkInDate != null && checkOutDate != null && room != null) {
            long diffInMillies = checkOutDate.getTime() - checkInDate.getTime();
            long diffInDays = diffInMillies / (1000 * 60 * 60 * 24);
            return diffInDays * room.getPrice();
        }
        return 0.0;
    }

    // Getters and setters
    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public Date getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(Date checkInDate) {
        this.checkInDate = checkInDate;
        this.totalCost = calculateTotalCost();
    }

    public Date getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
        this.totalCost = calculateTotalCost();
    }

    public double getTotalCost() {
        return totalCost;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId=" + reservationId +
                ", guest=" + guest.getName() +
                ", room=" + room.getRoomId() +
                ", checkInDate=" + checkInDate +
                ", checkOutDate=" + checkOutDate +
                ", totalCost=" + totalCost +
                '}';
    }
}