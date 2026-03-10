import java.net.*;

public class UDPClient {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();

            String msg = "Student Request Data";
            byte[] send = msg.getBytes();

            InetAddress ip = InetAddress.getByName("localhost");

            DatagramPacket packet =
                    new DatagramPacket(send, send.length, ip, 6000);

            socket.send(packet);

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}