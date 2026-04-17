import java.net.*;
import java.io.*;

public class server {
    public static void main(String[] args) {
        try {
            ServerSocket s = new ServerSocket(12345);
            System.out.println("Menunggu koneksi...");
            Socket server = s.accept();
            BufferedReader in = new BufferedReader(
                new InputStreamReader(server.getInputStream())
            );
            String pesan = in.readLine();
            System.out.println("pesan = " + pesan);
            server.close();
            s.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}