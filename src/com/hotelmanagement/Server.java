package com.hotelmanagement;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

/**
 * The Server class handles networking for the Hotel Management System.
 * It listens for client connections and processes requests to perform hotel operations.
 * This demonstrates client-server architecture in networking.
 */
public class Server {
    private static final int PORT = 12345;
    private HotelManager hotelManager;

    /**
     * Constructor for Server.
     */
    public Server() {
        this.hotelManager = new HotelManager();
    }

    /**
     * Starts the server and listens for client connections.
     */
    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started on port " + PORT);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());
                // Handle client in a new thread
                new Thread(() -> handleClient(clientSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Handles a client connection.
     * @param clientSocket The client socket.
     */
    private void handleClient(Socket clientSocket) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

            String request;
            while ((request = in.readLine()) != null) {
                String response = processRequest(request);
                out.println(response);
                if (request.equals("EXIT")) {
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Processes a client request.
     * @param request The request string.
     * @return The response string.
     */
    private String processRequest(String request) {
        String[] parts = request.split(" ");
        String command = parts[0];

        switch (command) {
            case "ADD_ROOM":
                // ADD_ROOM roomId type price available
                if (parts.length == 5) {
                    int roomId = Integer.parseInt(parts[1]);
                    String type = parts[2];
                    double price = Double.parseDouble(parts[3]);
                    boolean available = Boolean.parseBoolean(parts[4]);
                    Room room;
                    if ("Standard".equals(type)) {
                        room = new StandardRoom(roomId, price, available);
                    } else if ("Luxury".equals(type)) {
                        room = new LuxuryRoom(roomId, price, available);
                    } else {
                        room = new StandardRoom(roomId, price, available);
                    }
                    hotelManager.addRoom(room);
                    return "Room added successfully.";
                }
                break;
            case "REGISTER_GUEST":
                // REGISTER_GUEST guestId name email phone
                if (parts.length == 5) {
                    int guestId = Integer.parseInt(parts[1]);
                    String name = parts[2];
                    String email = parts[3];
                    String phone = parts[4];
                    Guest guest = new Guest(guestId, name, email, phone, new java.util.Date());
                    hotelManager.registerGuest(guest);
                    return "Guest registered successfully.";
                }
                break;
            case "MAKE_RESERVATION":
                // MAKE_RESERVATION resId guestId roomId checkIn checkOut
                if (parts.length == 6) {
                    int resId = Integer.parseInt(parts[1]);
                    int guestId = Integer.parseInt(parts[2]);
                    int roomId = Integer.parseInt(parts[3]);
                    java.util.Date checkIn = java.sql.Date.valueOf(parts[4]);
                    java.util.Date checkOut = java.sql.Date.valueOf(parts[5]);
                    Guest guest = hotelManager.getGuestById(guestId);
                    Room room = hotelManager.getRoomById(roomId);
                    if (guest != null && room != null && room.isAvailable()) {
                        Reservation res = new Reservation(resId, guest, room, checkIn, checkOut);
                        hotelManager.makeReservation(res);
                        return "Reservation made successfully.";
                    } else {
                        return "Invalid guest or room not available.";
                    }
                }
                break;
            case "GET_AVAILABLE_ROOMS":
                List<Room> rooms = hotelManager.getAvailableRooms();
                StringBuilder sb = new StringBuilder("Available Rooms:\n");
                for (Room r : rooms) {
                    sb.append(r.toString()).append("\n");
                }
                return sb.toString();
            case "GET_RESERVATIONS":
                List<Reservation> reservations = hotelManager.getAllReservations();
                StringBuilder sb2 = new StringBuilder("Reservations:\n");
                for (Reservation r : reservations) {
                    sb2.append(r.toString()).append("\n");
                }
                return sb2.toString();
            case "EXIT":
                return "Goodbye.";
            default:
                return "Unknown command.";
        }
        return "Invalid command format.";
    }

    /**
     * Main method to start the server.
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        Server server = new Server();
        server.start();
    }
}