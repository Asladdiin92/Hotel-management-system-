package com.hotelmanagement;

/**
 * The Room abstract class represents a hotel room in the Hotel Management System.
 * It encapsulates the properties of a room and provides a base for different room types.
 * This demonstrates abstraction and inheritance in OOP.
 */
public abstract class Room {
    // Private fields to encapsulate room data
    private int roomId;
    private String type;
    private double price;
    private boolean available;

    /**
     * Default constructor for Room.
     * Initializes a room with default values.
     */
    public Room() {
        this.roomId = 0;
        this.type = "";
        this.price = 0.0;
        this.available = true;
    }

    /**
     * Parameterized constructor for Room.
     * @param roomId The unique identifier for the room.
     * @param type The type of the room (e.g., Single, Double, Suite).
     * @param price The price per night for the room.
     * @param available The availability status of the room.
     */
    public Room(int roomId, String type, double price, boolean available) {
        this.roomId = roomId;
        this.type = type;
        this.price = price;
        this.available = available;
    }

    /**
     * Gets the room ID.
     * @return The room ID.
     */
    public int getRoomId() {
        return roomId;
    }

    /**
     * Sets the room ID.
     * @param roomId The room ID to set.
     */
    public void setRoomId(int roomId) {
        this.roomId = roomId;
    }

    /**
     * Gets the room type.
     * @return The room type.
     */
    public String getType() {
        return type;
    }

    /**
     * Sets the room type.
     * @param type The room type to set.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Gets the room price.
     * @return The room price.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the room price.
     * @param price The room price to set.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Checks if the room is available.
     * @return True if available, false otherwise.
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Sets the availability of the room.
     * @param available The availability status to set.
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Abstract method to get a description of the room.
     * Subclasses will provide specific implementations.
     * @return A description string.
     */
    public abstract String getDescription();

    /**
     * Returns a string representation of the Room object.
     * @return A string describing the room.
     */
    @Override
    public String toString() {
        return "Room{" +
                "roomId=" + roomId +
                ", type='" + type + '\'' +
                ", price=" + price +
                ", available=" + available +
                '}';
    }
}