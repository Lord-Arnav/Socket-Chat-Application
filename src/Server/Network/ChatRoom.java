import java.util.concurrent.CopyOnWriteArrayList;

public class ChatRoom {

    private String roomName;

    private CopyOnWriteArrayList<ClientHandler>
            clients =
            new CopyOnWriteArrayList<>();

    public ChatRoom(String roomName) {

        this.roomName = roomName;
    }

    public String getRoomName() {

        return roomName;
    }

    public void addClient(
            ClientHandler client) {

        clients.add(client);
    }

    public void removeClient(
            ClientHandler client) {

        clients.remove(client);
    }

    public void broadcastMessage(
            String message,
            ClientHandler sender) {

        for (ClientHandler client : clients) {

            if (!client.getUsername()
                    .equals(sender.getUsername())) {

                client.sendMessage(message);
            }
        }
    }
}