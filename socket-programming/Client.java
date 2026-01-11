import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        BufferedReader userInput = null;
        try {
            Socket s = new Socket("localhost", 7410);
            System.out.println("Connected to server: " + s.getInetAddress().getHostAddress());
            System.out.println("Client IP Address: " + InetAddress.getLocalHost().getHostAddress());

            String message = "Hello from client!";
            PrintWriter pw = new PrintWriter(s.getOutputStream(), true);
            pw.println(message);
            System.out.println("Client: " + message);

            BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
            String serverMessage = br.readLine();
            System.out.println("Server: " + serverMessage);

            System.out.println("Enter message to send to server (type 'exit' to quit): ");
            while (true) {
                userInput = new BufferedReader(new InputStreamReader(System.in));
                String userMessage = userInput.readLine();
                if (userMessage.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting...");
                    break;
                }
                pw.println(userMessage);
                pw.flush();
                serverMessage = br.readLine();
                System.out.println("Server: " + serverMessage);
            }
            s.close();

        } catch (Exception e) {
        }
    }
}