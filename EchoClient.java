import java.io.*;
import java.net.*;

public class EchoClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 10000;

        try (Socket socket = new Socket(host, port)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String message = "PING";
            long startTime = System.currentTimeMillis();

            // Send message to server
            out.println(message);

            // Wait for response
            String response = in.readLine();

            long endTime = System.currentTimeMillis();
            long roundTrip = endTime - startTime;

            System.out.println("Server replied: " + response);
            System.out.println("Round Trip Time: " + roundTrip + " ms");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
