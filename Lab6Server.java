import java.net.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public class Lab6Server {

    static Set<String> clients = ConcurrentHashMap.newKeySet();
    static final int TCP_PORT = 5000;
    static final String SERVER_IP = "localhost";

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(TCP_PORT, 50, InetAddress.getByName(SERVER_IP));
            System.out.println("✈️ Lab6 Travel Management Server Started");
            System.out.println("Server IP: " + SERVER_IP + " Port: " + TCP_PORT);

            while (true) {
                Socket socket = serverSocket.accept();
                new ClientHandler(socket).start(); // multi-client handling
            }

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }

    static class ClientHandler extends Thread {
        Socket socket;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                InetAddress ip = socket.getInetAddress();
                int port = socket.getPort();
                String clientInfo = ip.getHostAddress() + ":" + port;

                clients.add(clientInfo);
                System.out.println("Client Registered → " + clientInfo);

                DataOutputStream out = new DataOutputStream(socket.getOutputStream());
                out.writeUTF("✅ Registered in Lab6 Travel Notification System");

                socket.close();

            } catch (Exception e) {
                System.out.println("Client Handler Error: " + e.getMessage());
            }
        }
    }
}
