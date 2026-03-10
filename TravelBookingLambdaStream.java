import java.util.*;
import java.util.stream.*;

class Booking {
    String bookingId;
    String traveler;
    String destination;
    double fare;

    Booking(String bookingId, String traveler, String destination, double fare) {
        this.bookingId = bookingId;
        this.traveler = traveler;
        this.destination = destination;
        this.fare = fare;
    }

    public String toString() {
        return bookingId + " | " + traveler + " | " + destination + " | ₹" + fare;
    }
}

public class TravelBookingLambdaStream {
    public static void main(String[] args) {

        List<Booking> bookings = Arrays.asList(
                new Booking("B001", "Aleena", "Goa", 3500),
                new Booking("B002", "Anjali", "Kochi", 2200),
                new Booking("B003", "Rahul", "Mumbai", 4200),
                new Booking("B004", "Meera", "Delhi", 1800),
                new Booking("B005", "John", "Goa", 3900)
        );
        Runnable greet = () -> System.out.println("Welcome to Travel Booking System!");
        greet.run();

        Consumer<String> showDestination = d -> System.out.println("Selected Destination: " + d);
        showDestination.accept("Goa");

   
        BiFunction<Double, Double, Double> addFare = (f1, f2) -> f1 + f2;
        System.out.println("Total Fare: ₹" + addFare.apply(2500.0, 1800.0));

     
        Function<String, String> formatId = id -> {
            String prefix = "BOOK-";
            return prefix + id.toUpperCase();
        };
        System.out.println(formatId.apply("b010"));

    
        System.out.println("\nBookings to Goa:");
        bookings.stream()
                .filter(b -> b.destination.equals("Goa"))
                .forEach(System.out::println);

  
        System.out.println("\nTraveler Names:");
        bookings.stream()
                .map(b -> b.traveler)
                .forEach(System.out::println);

        System.out.println("\nSorted by Fare:");
        bookings.stream()
                .sorted(Comparator.comparingDouble(b -> b.fare))
                .forEach(System.out::println);

       
        double totalFare = bookings.stream()
                .map(b -> b.fare)
                .reduce(0.0, (sum, fare) -> sum + fare);
        System.out.println("\nTotal Fare of All Bookings: ₹" + totalFare);

        List<String> destinationList = bookings.stream()
                .map(b -> b.destination)
                .distinct()
                .collect(Collectors.toList());
        System.out.println("\nList of Unique Destinations: " + destinationList);

   
        Set<String> travelerSet = bookings.stream()
                .map(b -> b.traveler)
                .collect(Collectors.toSet());
        System.out.println("Traveler Set: " + travelerSet);

  
        Map<String, String> bookingMap = bookings.stream()
                .collect(Collectors.toMap(b -> b.bookingId, b -> b.traveler));
        System.out.println("Booking Map (ID → Traveler): " + bookingMap);
    }
}
