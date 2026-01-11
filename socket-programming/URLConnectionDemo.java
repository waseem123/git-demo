import java.net.URL;
import java.net.URLConnection;
import java.io.*;

public class URLConnectionDemo {
    public static void main(String[] args){
        try{
            URL url = new URL("https://www.google.com");
            URLConnection urlConnection = url.openConnection();
            BufferedReader in = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()));
            String inputLine = in.readLine();
            while (inputLine != null) {
                System.out.println(inputLine);
                inputLine = in.readLine();
            }
            in.close();
        }catch(Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}