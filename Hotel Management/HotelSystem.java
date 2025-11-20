import java.io.*;
import java.util.*;

public class HotelSystem {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();
    File file = new File("bookings.txt");

    public HotelSystem() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
        rooms.add(new Room(302, "Suite"));

        loadBookings();
    }

    private void loadBookings() {
        try {
            if (!file.exists()) return;
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String[] data = sc.nextLine().split(",");
                String name = data[0];
                int room = Integer.parseInt(data[1]);
                String type = data[2];

                bookings.add(new Booking(name, room, type));

                // Mark room booked
                for (Room r : rooms) {
                    if (r.getRoomNumber() == room)
                        r.bookRoom();
                }
            }
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveBookings() {
        try {
            PrintWriter pw = new PrintWriter(file);

            for (Booking b : bookings) {
                pw.println(b);
            }
            pw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchRooms(String type) {
        System.out.println("\nAvailable " + type + " Rooms:");
        for (Room r : rooms) {
            if (r.getType().equalsIgnoreCase(type) && !r.isBooked()) {
                System.out.println("Room No: " + r.getRoomNumber());
            }
        }
    }

    public void bookRoom(String customerName, String type) {
        for (Room r : rooms) {
            if (r.getType().equalsIgnoreCase(type) && !r.isBooked()) {
                r.bookRoom();
                Booking b = new Booking(customerName, r.getRoomNumber(), r.getType());
                bookings.add(b);
                saveBookings();

                System.out.println("Room " + r.getRoomNumber() + " booked successfully!");
                return;
            }
        }
        System.out.println("No " + type + " rooms available.");
    }

    public void cancelBooking(int roomNumber) {
        Iterator<Booking> it = bookings.iterator();

        while (it.hasNext()) {
            Booking b = it.next();
            if (b.getRoomNumber() == roomNumber) {
                it.remove();
                saveBookings();

                for (Room r : rooms) {
                    if (r.getRoomNumber() == roomNumber)
                        r.cancelBooking();
                }

                System.out.println("Booking for room " + roomNumber + " cancelled.");
                return;
            }
        }
        System.out.println("No booking found for this room.");
    }

    public void showAllBookings() {
        System.out.println("\n===== ALL BOOKINGS =====");
        for (Booking b : bookings) {
            System.out.println("Name: " + b.getCustomerName() + " | Room: " + b.getRoomNumber() + " | Type: " + b.getType());
        }
    }
}
