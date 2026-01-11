import java.net.*;

public class InetAddressDemo {
    public static void main(String[] args) {
        try{
        InetAddress ip = InetAddress.getLocalHost();
        System.out.println("IP Address: " + ip.getHostAddress());
        System.out.println("Host Name: " + ip.getHostName());
        System.out.println("Canonical Host Name: " + ip.getCanonicalHostName());
        System.out.println("Is Loopback Address: " + ip.isLoopbackAddress());
        System.out.println("_______________________________");


        InetAddress ip2 = InetAddress.getByName("www.flipkart.com");
        System.out.println("IP Address of www.google.com: " + ip2.getHostAddress());
        System.out.println("Host Name of www.google.com: " + ip2.getHostName());
        }catch (UnknownHostException e) {
            System.out.println("Unable to get IP address: " + e.getMessage());
        }
    }
} 