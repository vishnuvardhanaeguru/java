import java.io.*;
import java.net.*;

public class EchoServer {
    public static void main(String[] args) {
        int port = 10000;
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Echo Server is running on port " + port);

            while (true) {
                Socket socket = server.accept();
                System.out.println("Client connected: " + socket.getInetAddress());

                // Create input and output streams
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                );
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                // Read message from client
                String message = in.readLine();
                System.out.println("Received: " + message);

                // Send same message back to client (echo)
                out.println("Echo: " + message);

                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
