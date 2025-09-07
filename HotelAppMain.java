package assignment;
import java.util.*;

class Room {
    protected int roomNo;
    protected String type;
    protected double basePrice;
    protected boolean isBooked;

    public Room(int roomNo, String type, double basePrice) {
        this.roomNo = roomNo;
        this.type = type;
        this.basePrice = basePrice;
        this.isBooked = false;
    }
    public boolean checkAvailability() {
        return !isBooked;
    }
    public void book() {
        if (!isBooked) {
            isBooked = true;
            System.out.println("Room " + roomNo + " booked successfully.");
        } else {
            System.out.println("Room " + roomNo + " is already booked.");
        } }
    public void book(boolean withBreakfast) {
        book();
        if (withBreakfast) {
            System.out.println("Breakfast included for Room " + roomNo);
        }  }
    public void cancel() {
        if (isBooked) {
            isBooked = false;
            System.out.println("Room " + roomNo + " booking canceled.");
        } else {
            System.out.println("Room " + roomNo + " is not booked.");
        } }
    public double computeBill() {
        return basePrice;
    }
    public int getRoomNo() { return roomNo; }
    public String getType() { return type; }
    public boolean getStatus() { return isBooked; }
}
class DeluxeRoom extends Room {
    private boolean hasMiniBar;
    public DeluxeRoom(int roomNo, double basePrice, boolean hasMiniBar) {
        super(roomNo, "Deluxe", basePrice);
        this.hasMiniBar = hasMiniBar;
    }
    public double computeBill() {
        double total = basePrice + (hasMiniBar ? 500 : 0);
        return total * 1.1; // 10% tax
    }
}
class SuiteRoom extends Room {
    private boolean hasJacuzzi;

    public SuiteRoom(int roomNo, double basePrice, boolean hasJacuzzi) {
        super(roomNo, "Suite", basePrice);
        this.hasJacuzzi = hasJacuzzi;
    }
    public double computeBill() {
        double total = basePrice + (hasJacuzzi ? 1000 : 0);
        return total * 1.15; // 15% tax
    }
}
class BookingService {
    private List<Room> rooms;
    private double totalRevenue;

    public BookingService() {
        rooms = new ArrayList<>();
        totalRevenue = 0;
    }
    public void addRoom(Room room) {
        rooms.add(room);
    }
    public void showAvailableRooms() {
        System.out.println("--- Available Rooms ---");
        for (Room r : rooms) {
            if (r.checkAvailability()) {
                System.out.println("RoomNo: " + r.getRoomNo() + ", Type: " + r.getType());
            }  }  }
    public Room findRoom(int roomNo) {
        for (Room r : rooms) {
            if (r.getRoomNo() == roomNo) return r;
        }
        return null;
    }
    public void generateInvoice(Room r) {
        if (r != null && r.getStatus()) {
            double bill = r.computeBill();
            System.out.println("Invoice for Room " + r.getRoomNo() + ": Rs." + bill);
            totalRevenue += bill;
        } else {
            System.out.println("No active booking for Room " + (r != null ? r.getRoomNo() : "N/A"));
        } }
    public void dailyReport() {
        System.out.println("--- Daily Report ---");
        long occupied = rooms.stream().filter(Room::getStatus).count();
        System.out.println("Occupied Rooms: " + occupied);
        System.out.println("Total Revenue: Rs." + totalRevenue);
    }}
public class HotelAppMain {
    public static void main(String[] args) {
        BookingService service = new BookingService();
        service.addRoom(new Room(101, "Standard", 2000));
        service.addRoom(new DeluxeRoom(102, 3000, true));
        service.addRoom(new DeluxeRoom(103, 3200, false));
        service.addRoom(new SuiteRoom(201, 5000, true));
        service.addRoom(new SuiteRoom(202, 4800, false));
        Scanner sc = new Scanner(System.in);
        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Hotel Booking System ---");
            System.out.println("1. Show Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Generate Invoice");
            System.out.println("5. Daily Report");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    service.showAvailableRooms();
                    break;
                case 2:
                    System.out.print("Enter Room No to book: ");
                    int rNo = sc.nextInt();
                    Room r = service.findRoom(rNo);
                    if (r != null) {
                        System.out.print("Include breakfast? (true/false): ");
                        boolean bf = sc.nextBoolean();
                        r.book(bf);
                    } else {
                        System.out.println("Room not found.");
                    }
                    break;
                case 3:
                    System.out.print("Enter Room No to cancel: ");
                    rNo = sc.nextInt();
                    r = service.findRoom(rNo);
                    if (r != null) r.cancel();
                    else System.out.println("Room not found.");
                    break;
                case 4:
                    System.out.print("Enter Room No for invoice: ");
                    rNo = sc.nextInt();
                    r = service.findRoom(rNo);
                    service.generateInvoice(r);
                    break;
                case 5:
                    service.dailyReport();
                    break;
                case 6:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }}
        sc.close();
    }}