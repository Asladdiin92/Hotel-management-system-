package com.hotelmanagement;

/**
 * The LuxuryRoom class extends the Room abstract class.
 * It represents a luxury hotel room with premium amenities.
 * This demonstrates inheritance and polymorphism.
 */
public class LuxuryRoom extends Room {

    /**
     * Constructor for LuxuryRoom.
     * @param roomId The room ID.
     * @param price The price.
     * @param available Availability.
     */
    public LuxuryRoom(int roomId, double price, boolean available) {
        super(roomId, "Luxury", price, available);
    }

    /**
     * Provides a description of the luxury room.
     * @return The description.
     */
    @Override
    public String getDescription() {
        return "A luxurious room with premium amenities and stunning views.";
    }

    /**
     * Overrides the toString to include description.
     * Demonstrates polymorphism.
     * @return String representation.
     */
    @Override
    public String toString() {
        return super.toString() + " - " + getDescription();
    }
}