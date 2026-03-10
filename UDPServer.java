import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(6000);

            byte[] receive = new byte[1024];
            DatagramPacket packet = new DatagramPacket(receive, receive.length);

            socket.receive(packet);

            String msg = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Client Message: " + msg);

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}