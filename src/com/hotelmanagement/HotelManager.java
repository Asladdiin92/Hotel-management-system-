package com.hotelmanagement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The HotelManager class manages the hotel operations.
 * It provides methods to add rooms, register guests, make reservations, etc.
 * This class acts as the business logic layer, interacting with the database.
 */
public class HotelManager {
    private DatabaseConnection dbConnection;

    /**
     * Constructor for HotelManager.
     * Initializes the database connection.
     */
    public HotelManager() {
        try {
            this.dbConnection = DatabaseConnection.getInstance();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Adds a new room to the database.
     * @param room The room to add.
     */
    public void addRoom(Room room) {
        String sql = "INSERT INTO rooms (room_id, type, price, available) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, room.getRoomId());
            pstmt.setString(2, room.getType());
            pstmt.setDouble(3, room.getPrice());
            pstmt.setBoolean(4, room.isAvailable());
            pstmt.executeUpdate();
            System.out.println("Room added successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Registers a new guest.
     * @param guest The guest to register.
     */
    public void registerGuest(Guest guest) {
        String sql = "INSERT INTO guests (guest_id, name, email, phone, registration_date) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, guest.getGuestId());
            pstmt.setString(2, guest.getName());
            pstmt.setString(3, guest.getEmail());
            pstmt.setString(4, guest.getPhone());
            pstmt.setLong(5, guest.getRegistrationDate().getTime());
            pstmt.executeUpdate();
            System.out.println("Guest registered successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Makes a reservation.
     * @param reservation The reservation to make.
     */
    public void makeReservation(Reservation reservation) {
        String sql = "INSERT INTO reservations (reservation_id, guest_id, room_id, check_in_date, check_out_date, total_cost) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, reservation.getReservationId());
            pstmt.setInt(2, reservation.getGuest().getGuestId());
            pstmt.setInt(3, reservation.getRoom().getRoomId());
            pstmt.setLong(4, reservation.getCheckInDate().getTime());
            pstmt.setLong(5, reservation.getCheckOutDate().getTime());
            pstmt.setDouble(6, reservation.getTotalCost());
            pstmt.executeUpdate();
            // Update room availability
            updateRoomAvailability(reservation.getRoom().getRoomId(), false);
            System.out.println("Reservation made successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates room availability.
     * @param roomId The room ID.
     * @param available The availability status.
     */
    private void updateRoomAvailability(int roomId, boolean available) {
        String sql = "UPDATE rooms SET available = ? WHERE room_id = ?";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setBoolean(1, available);
            pstmt.setInt(2, roomId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Gets all available rooms.
     * @return List of available rooms.
     */
    public List<Room> getAvailableRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE available = true";
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Room room = createRoomFromResultSet(rs);
                rooms.add(room);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rooms;
    }

    /**
     * Creates a Room object from ResultSet based on type.
     * @param rs The ResultSet.
     * @return The Room object.
     * @throws SQLException
     */
    private Room createRoomFromResultSet(ResultSet rs) throws SQLException {
        int roomId = rs.getInt("room_id");
        String type = rs.getString("type");
        double price = rs.getDouble("price");
        boolean available = rs.getBoolean("available");
        if ("Standard".equals(type)) {
            return new StandardRoom(roomId, price, available);
        } else if ("Luxury".equals(type)) {
            return new LuxuryRoom(roomId, price, available);
        } else {
            // Default to StandardRoom
            return new StandardRoom(roomId, price, available);
        }
    }

    /**
     * Gets all reservations.
     * @return List of reservations.
     */
    public List<Reservation> getAllReservations() {
        List<Reservation> reservations = new ArrayList<>();
        String sql = "SELECT * FROM reservations";
        try (Statement stmt = dbConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                // Need to fetch guest and room as well
                Guest guest = getGuestById(rs.getInt("guest_id"));
                Room room = getRoomById(rs.getInt("room_id"));
                Reservation res = new Reservation(rs.getInt("reservation_id"), guest, room,
                        new Date(rs.getLong("check_in_date")), new Date(rs.getLong("check_out_date")));
                reservations.add(res);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reservations;
    }

    /**
     * Gets a guest by ID.
     * @param guestId The guest ID.
     * @return The Guest object.
     */
    public Guest getGuestById(int guestId) {
        String sql = "SELECT * FROM guests WHERE guest_id = ?";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, guestId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Guest(rs.getInt("guest_id"), rs.getString("name"), rs.getString("email"),
                        rs.getString("phone"), new Date(rs.getLong("registration_date")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Gets a room by ID.
     * @param roomId The room ID.
     * @return The Room object.
     */
    public Room getRoomById(int roomId) {
        String sql = "SELECT * FROM rooms WHERE room_id = ?";
        try (PreparedStatement pstmt = dbConnection.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, roomId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return createRoomFromResultSet(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Closes the database connection.
     */
    public void close() {
        dbConnection.closeConnection();
    }
}