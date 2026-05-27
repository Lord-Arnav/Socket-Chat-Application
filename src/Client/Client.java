import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("1. Register");
            System.out.println("2. Login");

            int choice = Integer.parseInt(
                    sc.nextLine());

            System.out.print("Username: ");

            String username = sc.nextLine();

            System.out.print("Password: ");

            String password = sc.nextLine();

            boolean authenticated = false;

            if (choice == 1) {

                User user = new User(username, password);

                authenticated = UserDAO.registerUser(user);

                if (authenticated) {

                    System.out.println(
                            "Registration successful!");

                } else {

                    System.out.println(
                            "Username already exists.");

                    return;
                }

            } else if (choice == 2) {

                authenticated = UserDAO.loginUser(
                        username,
                        password);

                if (authenticated) {

                    System.out.println(
                            "Login successful!");

                } else {

                    System.out.println(
                            "Invalid credentials.");

                    return;
                }
            }

            Socket socket = new Socket("localhost", 5000);

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            output.println(username);

            System.out.println(
                    "Connected to chat server!");

            Thread receiveThread = new Thread(() -> {

                try {

                    String message;

                    while ((message = input.readLine()) != null) {

                        System.out.println(message);

                    }

                } catch (Exception e) {

                    e.printStackTrace();

                }
            });

            Thread sendThread = new Thread(() -> {

                while (true) {

                    String message = sc.nextLine();

                    output.println(message);

                }
            });

            receiveThread.start();
            sendThread.start();

            // your receiveThread
            // your sendThread

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}