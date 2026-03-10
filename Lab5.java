import java.net.InetAddress;
import java.net.URL;
import java.net.URLConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Lab5 {

    // -------- InetAddress Demo --------
    public static void checkTravelServer() {
        try {
            System.out.println("=== Travel Server Network Details ===");

            // Example travel website
            InetAddress travelServer = InetAddress.getByName("www.makemytrip.com");

            System.out.println("Host Name       : " + travelServer.getHostName());
            System.out.println("IP Address      : " + travelServer.getHostAddress());
            System.out.println("Reachable (3s)  : " + travelServer.isReachable(3000));

            System.out.println();

        } catch (Exception e) {
            System.out.println("Error checking travel server connectivity");
        }
    }

    // -------- URLConnection Demo --------
    public static void fetchTravelWebsiteData() {
        try {
            System.out.println("=== Fetching Travel Website Data ===");

            // Travel portal URL
            URL url = new URL("https://www.example.com");

            URLConnection connection = url.openConnection();
            connection.connect();

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (Exception e) {
    e.printStackTrace();   // IMPORTANT
}

    }

    // -------- Main Method --------
    public static void main(String[] args) {

        System.out.println("TRAVEL MANAGEMENT SYSTEM\n");

        // Check travel server availability
        checkTravelServer();

        // Fetch travel-related online data
        fetchTravelWebsiteData();
    }
}
