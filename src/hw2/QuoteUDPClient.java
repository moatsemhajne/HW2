package hw2;

import java.net.*;
import java.util.Scanner;

public class QuoteUDPClient {

    public static void main(String[] args) {

        try (DatagramSocket socket = new DatagramSocket();
             Scanner scanner = new Scanner(System.in)) {

            InetAddress address = InetAddress.getByName("localhost");

            while (true) {

                // קליטת בקשה מהמשתמש
                System.out.print("Enter GET or exit: ");
                String message = scanner.nextLine();

                // בדיקת תקינות הקלט
                if (!message.equals("GET") &&
                    !message.equals("exit")) {

                    System.out.println("Invalid input");
                    continue;
                }

                byte[] data = message.getBytes();

                // יצירת חבילה לשליחה לשרת
                DatagramPacket request = new DatagramPacket(
                        data,
                        data.length,
                        address,
                        8080);

                // שליחת הבקשה
                socket.send(request);

                // בדיקה האם המשתמש רוצה לסיים
                if (message.equals("exit")) {
                    break;
                }

                // יצירת חבילה לקבלת תשובה
                byte[] buffer = new byte[1024];

                DatagramPacket response = new DatagramPacket(
                        buffer, buffer.length);

                // קבלת הציטוט מהשרת
                socket.receive(response);

                String quote = new String(
                        response.getData(), 0, response.getLength());

                // הדפסת הציטוט
                System.out.println("Quote: " + quote);
            }

            System.out.println("Client closed");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}