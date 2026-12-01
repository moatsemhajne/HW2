package hw2;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class CalculatorTCPClient {

    public static void main(String[] args) {

        try (Socket socket = new Socket("localhost", 9090);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(
                     socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to server");

            while (true) {

                // קליטת תרגיל מהמשתמש
                System.out.print("Enter expression: ");
                String expression = scanner.nextLine();

                // שליחת התרגיל לשרת
                out.println(expression);

                // בדיקה האם המשתמש רוצה לסיים
                if (expression.equals("exit")) {
                    break;
                }

                // קבלת התוצאה מהשרת
                String result = in.readLine();

                // הדפסת התרגיל והתוצאה
                System.out.println(expression + " = " + result);
            }

            System.out.println("Disconnected from server");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}