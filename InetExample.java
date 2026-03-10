import java.net.*;

public class InetExample {
    public static void main(String[] args) {
        try {
            // Local system details
            InetAddress local = InetAddress.getLocalHost();
            System.out.println("Local Host Name: " + local.getHostName());
            System.out.println("Local IP Address: " + local.getHostAddress());

            // Check another host
            InetAddress other = InetAddress.getByName("localhost");
            System.out.println("Other Host Name: " + other.getHostName());
            System.out.println("Other IP Address: " + other.getHostAddress());

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}