import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) {
        BufferedReader userInput = null;
        try {
            ServerSocket sc = new ServerSocket(7410);
            System.out.println("Server started on port 7410");
            System.out.println("Waiting for client to connect...");
            Socket s = sc.accept();
            System.out.println("Client connected: " + s.getInetAddress().getHostAddress());

            BufferedReader br = new BufferedReader(new InputStreamReader(s.getInputStream()));
            String clientMessage = br.readLine();
            System.out.println("Client: " + clientMessage);

            PrintWriter pw = new PrintWriter(s.getOutputStream(), true);
            pw.println("Hello from server!");
            System.out.println("Server: Hello from server!");
            System.out.println("Waiting for message from client...");

            while (true) {
                clientMessage = br.readLine();
                if (clientMessage.equalsIgnoreCase("exit")) {
                    System.out.println("Client disconnected.");
                    break;
                }
                System.out.println("Client: " + clientMessage);

                userInput = new BufferedReader(new InputStreamReader(System.in));
                String serverResponse = userInput.readLine();
                pw.println(serverResponse);
                System.out.println("Server: " + serverResponse);
            }

            pw.flush();

            s.close();
        } catch (Exception e) {
        }
    }
}