import java.net.*;

public class Server {

    public static void main(String[] args) {

        try {

            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server started...");

            while (true) {

                Socket socket = serverSocket.accept();

                ClientHandler clientHandler =
                        new ClientHandler(socket);

                Thread thread = new Thread(clientHandler);

                thread.start();

            }

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}