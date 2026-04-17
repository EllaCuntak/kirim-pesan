import java.net.*;
import java.io.*;

public class client {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("10.8.0.36", 12345);
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            out.write("Halo Lina Faizatus S.");
            out.flush();
            s.close();
            System.out.println("Pesan terkirim!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}