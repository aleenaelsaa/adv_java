import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);

            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            DataInputStream dis = new DataInputStream(socket.getInputStream());

            dos.writeUTF("Get Attendance");

            String response = dis.readUTF();
            System.out.println("Server Response: " + response);

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}