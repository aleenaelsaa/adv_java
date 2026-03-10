import java.util.ArrayList;

interface GenericStorage<T> {
    void addItem(T item);
    T getItem(int index);
    boolean searchItem(T item);
}

class Storage<T> implements GenericStorage<T> {
    private ArrayList<T> list = new ArrayList<>();

    @Override
    public void addItem(T item) {
        list.add(item);
    }

    @Override
    public T getItem(int index) {
        return list.get(index);
    }

    @Override
    public boolean searchItem(T item) {
        return list.contains(item);
    }

    public ArrayList<T> getList() {
        return list;
    }
}

class DisplayUtil {
    public static <T> void displayList(ArrayList<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }
}

class TravelBooking {
    private String bookingId;
    private String customerName;
    private String destination;

    public TravelBooking(String bookingId, String customerName, String destination) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.destination = destination;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TravelBooking)) return false;
        TravelBooking b = (TravelBooking) obj;
        return bookingId.equals(b.bookingId);
    }

    @Override
    public String toString() {
        return "BookingID: " + bookingId + ", Customer: " + customerName + ", Destination: " + destination;
    }
}

public class Lab1 {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        Storage<TravelBooking> bookingStorage = new Storage<>();

        int choice;
        do {
            System.out.println("\\n--- Travel Booking System Menu ---");
            System.out.println("1. Add Booking");
            System.out.println("2. Retrieve Booking by Index");
            System.out.println("3. Search for Booking");
            System.out.println("All Bookings:");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Booking ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Destination: ");
                    String dest = sc.nextLine();
                    bookingStorage.addItem(new TravelBooking(id, name, dest));
                    System.out.println("Booking added successfully.");
                    break;

                case 2:
                    System.out.print("Enter index: ");
                    int index = sc.nextInt();
                    try {
                        System.out.println("Booking: " + bookingStorage.getItem(index));
                    } catch (Exception e) {
                        System.out.println("Invalid index.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Booking ID to search: ");
                    String sid = sc.nextLine();
                    boolean found = bookingStorage.searchItem(new TravelBooking(sid, "", ""));
                    System.out.println(found ? "Booking found." : "Booking not found.");
                    break;

                case 4:
                    System.out.println("All Bookings:");
                    DisplayUtil.displayList(bookingStorage.getList());
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        sc.close();
    }
}

