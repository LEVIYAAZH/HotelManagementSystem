import java.util.*;

class Room {
    int roomNumber;
    String category;
    String customerName;
    int days;
    boolean isBooked;

    Room(int roomNumber, String category) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.customerName = "";
        this.days = 0;
        this.isBooked = false;
    }
}

public class HotelManagementSystem {
    static Room[] rooms = new Room[10];
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Initialize rooms with categories
        for (int i = 0; i < rooms.length; i++) {
            if (i < 4)
                rooms[i] = new Room(i + 1, "Standard");
            else if (i < 7)
                rooms[i] = new Room(i + 1, "Deluxe");
            else
                rooms[i] = new Room(i + 1, "Suite");
        }

        int choice;
        do {
            System.out.println("\n====== HOTEL MANAGEMENT SYSTEM ======");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Checkout & Generate Bill");
            System.out.println("4. Search Customer");
            System.out.println("5. Rate Service");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    viewRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    checkoutRoom();
                    break;
                case 4:
                    searchCustomer();
                    break;
                case 5:
                    rateService();
                    break;
                case 6:
                    System.out.println("Thank you! Visit again 😊");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    static void viewRooms() {
        System.out.println("\nRoom Details:");
        for (Room r : rooms) {
            System.out.print("Room " + r.roomNumber + " (" + r.category + ") - ");
            if (r.isBooked)
                System.out.println("Booked by " + r.customerName + " for " + r.days + " days");
            else
                System.out.println("Available");
        }
    }

    static void bookRoom() {
        System.out.print("Enter room number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();

        if (roomNo < 1 || roomNo > 10) {
            System.out.println("Invalid room!");
            return;
        }

        Room r = rooms[roomNo - 1];

        if (r.isBooked) {
            System.out.println("Room already booked!");
        } else {
            System.out.print("Enter customer name: ");
            r.customerName = sc.nextLine();
            System.out.print("Enter number of days: ");
            r.days = sc.nextInt();
            r.isBooked = true;

            System.out.println("Room booked successfully!");
        }
    }

    static void checkoutRoom() {
        System.out.print("Enter room number: ");
        int roomNo = sc.nextInt();

        if (roomNo < 1 || roomNo > 10) {
            System.out.println("Invalid room!");
            return;
        }

        Room r = rooms[roomNo - 1];

        if (!r.isBooked) {
            System.out.println("Room is empty!");
        } else {
            int rate = getRate(r.category);
            int total = rate * r.days;

            System.out.println("\n===== BILL =====");
            System.out.println("Customer: " + r.customerName);
            System.out.println("Room Type: " + r.category);
            System.out.println("Days Stayed: " + r.days);
            System.out.println("Rate per Day: ₹" + rate);
            System.out.println("Total Amount: ₹" + total);

            // Reset room
            r.customerName = "";
            r.days = 0;
            r.isBooked = false;
        }
    }

    static int getRate(String category) {
        switch (category) {
            case "Standard": return 1000;
            case "Deluxe": return 2000;
            case "Suite": return 3000;
            default: return 0;
        }
    }

    static void searchCustomer() {
        System.out.print("Enter customer name to search: ");
        String name = sc.nextLine();

        boolean found = false;
        for (Room r : rooms) {
            if (r.isBooked && r.customerName.equalsIgnoreCase(name)) {
                System.out.println("Found in Room " + r.roomNumber + " (" + r.category + ")");
                found = true;
            }
        }

        if (!found)
            System.out.println("Customer not found!");
    }

    static void rateService() {
        System.out.print("Rate our service (1-5): ");
        int rating = sc.nextInt();

        if (rating >= 4)
            System.out.println("Thank you! 🌟");
        else
            System.out.println("We will improve 🙏");
    }
}