package com.hotelmanagement;

/**
 * The StandardRoom class extends the Room abstract class.
 * It represents a standard hotel room with basic amenities.
 * This demonstrates inheritance in OOP.
 */
public class StandardRoom extends Room {

    /**
     * Constructor for StandardRoom.
     * @param roomId The room ID.
     * @param price The price.
     * @param available Availability.
     */
    public StandardRoom(int roomId, double price, boolean available) {
        super(roomId, "Standard", price, available);
    }

    /**
     * Provides a description of the standard room.
     * @return The description.
     */
    @Override
    public String getDescription() {
        return "A comfortable standard room with basic amenities.";
    }
}