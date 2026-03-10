import java.util.*;
import java.util.stream.*;

class TravelPackage {
    int id;
    String name;
    double price;

    public TravelPackage(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return id + " - " + name + " : ₹" + price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
}

public class Lab2 {

    public static void main(String[] args) {

        // Sample travel package list
        List<TravelPackage> packages = Arrays.asList(
            new TravelPackage(101, "Goa Trip", 12000),
            new TravelPackage(102, "Manali Adventure", 18000),
            new TravelPackage(103, "Kerala Backwaters", 15000),
            new TravelPackage(104, "Delhi Agra Tour", 9000)
        );

        System.out.println("===== LAMBDA EXPRESSIONS =====\n");

        // 1. Lambda with NO argument
        Runnable greet = () -> System.out.println("Welcome to Travel Management System!");
        greet.run();

        // 2. Lambda with ONE argument
        java.util.function.Consumer<String> showDestination =
            destination -> System.out.println("Selected Destination: " + destination);
        showDestination.accept("Manali");

        // 3. Lambda with TWO arguments
        java.util.function.BiFunction<Integer, Integer, Integer> addIds =
            (a, b) -> a + b;
        System.out.println("Sum of two package IDs: " + addIds.apply(101, 102));

        // 4. Block Lambda Expression
        java.util.function.Function<TravelPackage, String> formatPackage =
            pkg -> {
                String info = "PACKAGE DETAILS:\n";
                info += "Name: " + pkg.getName() + "\n";
                info += "Price: ₹" + pkg.getPrice() + "\n";
                return info;
            };
        System.out.println("\n" + formatPackage.apply(new TravelPackage(200, "Test Package", 5000)));

        System.out.println("===== STREAM OPERATIONS =====\n");

        // 1. Filtering – get packages above ₹12,000
        List<TravelPackage> filtered = packages.stream()
                .filter(p -> p.getPrice() > 12000)
                .collect(Collectors.toList());
        System.out.println("Filtered (Price > 12000): " + filtered);

        // 2. Mapping – get only names
        List<String> names = packages.stream()
                .map(TravelPackage::getName)
                .collect(Collectors.toList());
        System.out.println("Names: " + names);

        // 3. Sorting – by price
        List<TravelPackage> sortedByPrice = packages.stream()
                .sorted(Comparator.comparing(TravelPackage::getPrice))
                .collect(Collectors.toList());
        System.out.println("Sorted by Price: " + sortedByPrice);

        // 4. Reducing – total price of all packages
        double totalCost = packages.stream()
                .map(TravelPackage::getPrice)
                .reduce(0.0, (a, b) -> a + b);
        System.out.println("Total Price of All Packages: ₹" + totalCost);

        // 5. Collecting results into a SET
        Set<String> uniqueNames = packages.stream()
                .map(TravelPackage::getName)
                .collect(Collectors.toSet());
        System.out.println("Names as SET: " + uniqueNames);

        // 6. Collecting into a MAP (id → name)
        Map<Integer, String> idNameMap = packages.stream()
                .collect(Collectors.toMap(
                        TravelPackage::getId,
                        TravelPackage::getName
                ));
        System.out.println("ID → Name MAP: " + idNameMap);
    }
}
