import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect to server at localhost on port 5000
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to server.");

            // Create input and output streams
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Send a message to server
            out.println("Hello Server!");

            // Read server's response
            String serverMessage = in.readLine();
            System.out.println("Server says: " + serverMessage);

            // Close everything
            in.close();
            out.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
