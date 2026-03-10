import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Server Started...");

            Socket socket = server.accept();
            System.out.println("Client Connected");

            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            String request = dis.readUTF();
            System.out.println("Client Request: " + request);

            dos.writeUTF("Attendance Record Sent Successfully");

            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}