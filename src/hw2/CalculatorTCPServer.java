package hw2;
import java.io.*;
import java.net.*;

public class CalculatorTCPServer {

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(9090)) {

            System.out.println("Server is listening on port 9090");

            while (true) {

                // המתנה לחיבור של לקוח
                try (Socket socket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(
                             new InputStreamReader(socket.getInputStream()));
                     PrintWriter out = new PrintWriter(
                             socket.getOutputStream(), true)) {

                    System.out.println("Client connected");

                    // שמירת התוצאה האחרונה של הלקוח
                    Double ans = null;

                    String expression;

                    while ((expression = in.readLine()) != null) {

                        if (expression.equals("exit")) {
                            break;
                        }

                        System.out.println("Received: " + expression);

                        try {

                            String[] parts = expression.split(" ", -1);

                            // בדיקת תקינות הביטוי
                            if (parts.length != 3 ||
                                parts[0].isEmpty() ||
                                parts[2].isEmpty() ||
                                !parts[1].matches("[+*/-]")) {

                                out.println("Error: Invalid expression");
                                continue;
                            }

                            // בדיקה האם קיימת תוצאה קודמת
                            if ((parts[0].equals("ANS") ||
                                 parts[2].equals("ANS")) && ans == null) {

                                out.println("Error: No previous result");
                                continue;
                            }

                            double num1 = parts[0].equals("ANS")
                                    ? ans : Double.parseDouble(parts[0]);

                            double num2 = parts[2].equals("ANS")
                                    ? ans : Double.parseDouble(parts[2]);

                            double result;

                            // ביצוע הפעולה החשבונית
                            switch (parts[1]) {

                                case "+":
                                    result = num1 + num2;
                                    break;

                                case "-":
                                    result = num1 - num2;
                                    break;

                                case "*":
                                    result = num1 * num2;
                                    break;

                                case "/":
                                    if (num2 == 0) {
                                        out.println("Error: Division by zero");
                                        continue;
                                    }

                                    result = num1 / num2;
                                    break;

                                default:
                                    out.println("Error: Invalid expression");
                                    continue;
                            }

                            // עדכון התוצאה רק לאחר חישוב מוצלח
                            ans = result;

                            // שליחת התוצאה ללקוח
                            out.println(result);

                        } catch (NumberFormatException e) {
                            out.println("Error: Invalid expression");
                        }
                    }

                    System.out.println("Client disconnected");

                } catch (IOException e) {
                    System.out.println(e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}