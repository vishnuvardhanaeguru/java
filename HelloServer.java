import java.io.*;
import java.net.*;

public class HelloServer {
    public static void main(String[] args) {
        int port = 6000;
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Hello Server is running on port " + port);

            while (true) {
                Socket socket = server.accept();
                System.out.println("Client connected: " + socket.getInetAddress());

                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

                String message = in.readLine();

                if (message != null && message.equalsIgnoreCase("HELLO")) {
                    out.println("ALIVE");
                } else {
                    out.println("UNKNOWN COMMAND");
                }

                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
