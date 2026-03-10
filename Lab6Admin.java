import java.net.*;
import java.util.Scanner;

public class Lab6Admin {

    static final String MULTICAST_IP = "230.0.0.1";
    static final int MULTICAST_PORT = 4446;

    public static void main(String[] args) {
        try {
            InetAddress group = InetAddress.getByName(MULTICAST_IP);
            DatagramSocket socket = new DatagramSocket();
            Scanner sc = new Scanner(System.in);

            System.out.println("🧑‍✈️ Lab6 Travel Admin Console Started");

            while (true) {
                System.out.print("\nEnter Travel Notification: ");
                String msg = sc.nextLine();

                DatagramPacket packet = new DatagramPacket(
                        msg.getBytes(),
                        msg.length(),
                        group,
                        MULTICAST_PORT
                );

                socket.send(packet);
                System.out.println("✅ Notification Broadcasted Successfully");
            }

        } catch (Exception e) {
            System.out.println("Admin Error: " + e.getMessage());
        }
    }
}
