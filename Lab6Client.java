import java.net.*;
import java.io.*;

public class Lab6Client {

   static final String SERVER_IP = "localhost";

    static final int SERVER_PORT = 5000;

    static final String MULTICAST_IP = "230.0.0.1";
    static final int MULTICAST_PORT = 4446;

    public static void main(String[] args) {
        try {
            // TCP Registration
            Socket socket = new Socket(SERVER_IP, SERVER_PORT);
            DataInputStream in = new DataInputStream(socket.getInputStream());
            System.out.println(in.readUTF());
            socket.close();

            // Join Multicast Group
            InetAddress group = InetAddress.getByName(MULTICAST_IP);
            MulticastSocket multicastSocket = new MulticastSocket(MULTICAST_PORT);
            multicastSocket.joinGroup(group);

            System.out.println("📡 Connected to Lab6 Travel Multicast Network");
            System.out.println("Waiting for notifications...\n");

            // Receive Messages
            while (true) {
                byte[] buffer = new byte[1024];
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                multicastSocket.receive(packet);

                String msg = new String(packet.getData(), 0, packet.getLength());
                System.out.println("✈️ Travel Alert: " + msg);
            }

        } catch (Exception e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}
