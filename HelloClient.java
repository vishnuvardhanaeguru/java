import java.io.*;
import java.net.*;

public class HelloClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 6000; // must match server port

        try (Socket socket = new Socket(host, port)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            out.println("HELLO");
            String response = in.readLine();
            System.out.println("Server Response: " + response);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
