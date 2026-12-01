package hw2;

import java.net.*;
import java.util.Random;

public class QuoteUDPServer {

    public static void main(String[] args) {

        // מערך המכיל חמישה ציטוטים
        String[] quotes = {
            "Knowledge is power.",
            "Never give up.",
            "Practice makes perfect.",
            "Time is money.",
            "Believe in yourself."
        };

        Random random = new Random();

        try (DatagramSocket socket = new DatagramSocket(8080)) {

            System.out.println("Server is listening on port 8080");

            while (true) {

                // יצירת חבילה לקבלת הודעה מהלקוח
                byte[] buffer = new byte[1024];

                DatagramPacket request = new DatagramPacket(
                        buffer, buffer.length);

                // קבלת בקשה מהלקוח
                socket.receive(request);

                String message = new String(
                        request.getData(), 0, request.getLength());

                System.out.println("Received: " + message);

                // בדיקה האם הלקוח רוצה לסיים
                if (message.equals("exit")) {
                    break;
                }

                if (!message.equals("GET")) {
                    continue;
                }

                // בחירת ציטוט אקראי
                String quote = quotes[random.nextInt(quotes.length)];

                byte[] data = quote.getBytes();

                // יצירת חבילה לשליחה ללקוח
                DatagramPacket response = new DatagramPacket(
                        data,
                        data.length,
                        request.getAddress(),
                        request.getPort());

                // שליחת הציטוט
                socket.send(response);

                System.out.println("Sent: " + quote);
            }

            System.out.println("Server closed");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}