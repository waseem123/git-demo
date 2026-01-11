import java.net.*;
import java.util.Scanner;
import java.io.*;
public class UDPReceiver {
    public static void main(String[] args){
        try {
            DatagramSocket socket = new DatagramSocket(6000);
            System.out.println("UDP Receiver started on port 6000");
            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            
            while (true) {
                socket.receive(packet);
                String message = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Received message: " + message);
                
                if (message.equalsIgnoreCase("exit")) {
                    System.out.println("Exiting receiver...");
                    break;
                }
            }
            
            socket.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}