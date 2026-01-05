package com.hotelmanagement;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

/**
 * The Client class connects to the server and sends requests for hotel operations.
 * It provides a simple command-line interface for interacting with the Hotel Management System.
 */
public class Client {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 12345;

    /**
     * Main method to run the client.
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        try (Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to server. Enter commands:");
            System.out.println("Commands:");
            System.out.println("ADD_ROOM <roomId> <type> <price> <available>");
            System.out.println("REGISTER_GUEST <guestId> <name> <email> <phone>");
            System.out.println("MAKE_RESERVATION <resId> <guestId> <roomId> <checkIn YYYY-MM-DD> <checkOut YYYY-MM-DD>");
            System.out.println("GET_AVAILABLE_ROOMS");
            System.out.println("GET_RESERVATIONS");
            System.out.println("EXIT");

            String userInput;
            while (true) {
                System.out.print("> ");
                userInput = scanner.nextLine();
                out.println(userInput);
                String response = in.readLine();
                System.out.println("Server: " + response);
                if (userInput.equals("EXIT")) {
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}