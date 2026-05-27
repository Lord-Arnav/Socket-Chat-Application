public class ChatService {

    public static void broadcastMessage(
            String message,
            ClientHandler sender) {

        for (ClientHandler client :
                ClientHandler.clients) {

            if (!client.getUsername()
                    .equals(sender.getUsername())) {

                client.sendMessage(message);

            }
        }
    }
}