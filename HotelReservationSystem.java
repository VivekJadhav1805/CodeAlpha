import java.io.*;
import java.util.*;

// ---------------- ROOM CLASS ----------------
class Room {
    int roomNumber;
    String category;
    boolean isBooked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.isBooked = false;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " (" + category + ") - " + (isBooked ? "Booked " : "Available ");
    }
}

// ---------------- RESERVATION CLASS ----------------
class Reservation {
    String customerName;
    int roomNumber;
    String category;

    Reservation(String customerName, int roomNumber, String category) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
    }

    @Override
    public String toString() {
        return "Reservation: " + customerName + " → Room " + roomNumber + " (" + category + ")";
    }
}

// ---------------- MAIN HOTEL SYSTEM ----------------
public class HotelReservationSystem {
    private static List<Room> rooms = new ArrayList<>();
    private static List<Reservation> reservations = new ArrayList<>();
    private static final String FILE = "reservations.txt"; // persistence

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        initializeRooms();
        loadReservations();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View All Reservations");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> viewRooms();
                case 2 -> bookRoom(sc);
                case 3 -> cancelReservation(sc);
                case 4 -> viewReservations();
                case 5 -> {
                    saveReservations();
                    System.out.println("Thank you for using the Hotel Reservation System!");
                    return;
                }
                default -> System.out.println("Invalid option! Try again.");
            }
        }
    }

    // ---------------- INITIAL DATA ----------------
    private static void initializeRooms() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    // ---------------- VIEW ROOMS ----------------
    private static void viewRooms() {
        System.out.println("\n--- Available Rooms ---");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    // ---------------- BOOK ROOM ----------------
    private static void bookRoom(Scanner sc) {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter room number to book: ");
        int roomNum = sc.nextInt();
        sc.nextLine();

        for (Room r : rooms) {
            if (r.roomNumber == roomNum && !r.isBooked) {
                r.isBooked = true;
                Reservation res = new Reservation(name, roomNum, r.category);
                reservations.add(res);
                System.out.println("Booking confirmed for " + name + " in " + r.category + " Room " + roomNum);
                return;
            }
        }
        System.out.println("Room not available!");
    }

    // ---------------- CANCEL RESERVATION ----------------
    private static void cancelReservation(Scanner sc) {
        System.out.print("Enter your name to cancel reservation: ");
        String name = sc.nextLine();

        Iterator<Reservation> iterator = reservations.iterator();
        while (iterator.hasNext()) {
            Reservation res = iterator.next();
            if (res.customerName.equalsIgnoreCase(name)) {
                iterator.remove();
                for (Room r : rooms) {
                    if (r.roomNumber == res.roomNumber) r.isBooked = false;
                }
                System.out.println("Reservation cancelled for " + name);
                return;
            }
        }
        System.out.println("No reservation found under that name.");
    }

    // ---------------- VIEW RESERVATIONS ----------------
    private static void viewReservations() {
        System.out.println("\n--- All Reservations ---");
        if (reservations.isEmpty()) {
            System.out.println("No reservations yet.");
        } else {
            for (Reservation r : reservations) {
                System.out.println(r);
            }
        }
    }

    // ---------------- SAVE TO FILE ----------------
    private static void saveReservations() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(new ArrayList<>(reservations));
        } catch (IOException e) {
            System.out.println("Error saving reservations!");
        }
    }

    // ---------------- LOAD FROM FILE ----------------
    @SuppressWarnings("unchecked")
    private static void loadReservations() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE))) {
            reservations = (List<Reservation>) in.readObject();
            // Restore booked status
            for (Reservation res : reservations) {
                for (Room r : rooms) {
                    if (r.roomNumber == res.roomNumber) r.isBooked = true;
                }
            }
        } catch (Exception ignored) {
        }
    }
}
