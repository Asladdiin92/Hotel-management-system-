# Hotel Management System

This is a Java-based Hotel Management System designed using Object-Oriented Programming (OOP) concepts. It includes database connectivity using SQLite and networking capabilities for client-server communication.

## Features

- **Room Management**: Add and manage different types of rooms (Standard, Luxury).
- **Guest Management**: Register and manage guest information.
- **Reservation System**: Make, view, and manage reservations.
- **Database Integration**: Uses SQLite for persistent storage.
- **Networking**: Client-server architecture for remote operations.

## OOP Concepts Used

- **Encapsulation**: Private fields with public getters/setters.
- **Inheritance**: Room subclasses (StandardRoom, LuxuryRoom).
- **Abstraction**: Abstract Room class with abstract methods.
- **Polymorphism**: Overridden methods in subclasses.
- **Association**: Relationships between Guest, Room, and Reservation.

## Project Structure

- `src/`: Source code
  - `Room.java`: Abstract base class for rooms.
  - `StandardRoom.java`: Standard room implementation.
  - `LuxuryRoom.java`: Luxury room implementation.
  - `Guest.java`: Guest class.
  - `Reservation.java`: Reservation class.
  - `DatabaseConnection.java`: Singleton for DB connection.
  - `HotelManager.java`: Business logic manager.
  - `Server.java`: Networking server.
  - `Client.java`: Networking client.
  - `Main.java`: Local demonstration.
- `lib/`: Libraries (SQLite JDBC driver).

## How to Run

### Prerequisites

- Java 8 or higher.
- SQLite JDBC driver (included in lib/).

### Compilation

Compile all Java files:

```bash
javac -cp lib/sqlite-jdbc-3.42.0.0.jar src/*.java
```

### Running the Local Demo

```bash
java -cp lib/sqlite-jdbc-3.42.0.0.jar:. src.Main
```

### Running the Server

```bash
java -cp lib/sqlite-jdbc-3.42.0.0.jar:. src.Server
```

### Running the Client

In another terminal:

```bash
java -cp lib/sqlite-jdbc-3.42.0.0.jar:. src.Client
```

Then, enter commands like:

- `ADD_ROOM 101 Standard 100.0 true`
- `REGISTER_GUEST 1 John Doe john@example.com 123-456-7890`
- `MAKE_RESERVATION 1 1 101 2023-12-01 2023-12-02`
- `GET_AVAILABLE_ROOMS`
- `GET_RESERVATIONS`
- `EXIT`

## Database

The system uses SQLite database (`hotel.db`) with tables for rooms, guests, and reservations.

## Networking

The server listens on port 12345. Clients can connect and send text-based commands.