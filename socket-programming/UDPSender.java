import java.net.*;
import java.util.Scanner;

class UDPSender {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress address = InetAddress.getByName("localhost");
            Scanner s = new Scanner(System.in);
            System.out.println("Enter message to send to server: ");
            while(true){
                String message = s.nextLine();
                if(message.equalsIgnoreCase("exit")){
                    System.out.println("Exiting...");
                    break;
                }
                byte[] buffer = message.getBytes();
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, 6000);
                socket.send(packet);
                System.out.println("Message sent to server: " + message);
            }
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("Error: " + e.getMessage());
        }
    }
}