import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelSystem hs = new HotelSystem();

        while (true) {
            System.out.println("\n======= HOTEL RESERVATION SYSTEM =======");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter type (Standard/Deluxe/Suite): ");
                    String type = sc.nextLine();
                    hs.searchRooms(type);
                    break;

                case 2:
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter room type (Standard/Deluxe/Suite): ");
                    String t = sc.nextLine();
                    hs.bookRoom(name, t);
                    break;

                case 3:
                    System.out.print("Enter room number to cancel: ");
                    int room = sc.nextInt();
                    hs.cancelBooking(room);
                    break;

                case 4:
                    hs.showAllBookings();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid input!");
            }
        }
    }
}
