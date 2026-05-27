import java.io.*;
import java.net.*;
import java.time.LocalTime;
import java.util.concurrent.CopyOnWriteArrayList;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;
    private String username;

    private ChatRoom currentRoom;

    public static CopyOnWriteArrayList<ClientHandler>
            clients =
            new CopyOnWriteArrayList<>();

    public ClientHandler(Socket socket) {

        try {

            this.socket = socket;

            input = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            output = new PrintWriter(
                    socket.getOutputStream(),
                    true);

            username = input.readLine();

            clients.add(this);

            currentRoom =
                    RoomManager.getRoom(
                            "general");

            currentRoom.addClient(this);

            loadChatHistory();

            System.out.println(
                    username + " connected.");

            currentRoom.broadcastMessage(
                    username + " joined the chat!",
                    this);

        } catch (Exception e) {

            closeEverything();

        }
    }

    public String getTime() {

        return "[" +
                LocalTime.now().withNano(0)
                + "]";
    }

    public String getUsername() {

        return username;
    }

    public void sendMessage(
            String message) {

        output.println(message);
    }

    public void loadChatHistory() {

        output.println(
                "----- CHAT HISTORY -----");

        for (String message :
                MessageDAO.loadMessages()) {

            output.println(message);
        }

        output.println(
                "------------------------");
    }

    public void sendUserList() {

        output.println(
                "Online Users:");

        for (ClientHandler client : clients) {

            output.println(
                    "- " + client.username);
        }
    }

    public void privateMessage(
            String message) {

        try {

            String[] parts =
                    message.split(" ", 3);

            if (parts.length < 3) {

                output.println(
                        "Usage: /pm username message");

                return;
            }

            String targetUser =
                    parts[1];

            String privateMsg =
                    parts[2];

            boolean found = false;

            for (ClientHandler client : clients) {

                if (client.username.equals(
                        targetUser)) {

                    client.output.println(
                            getTime()
                                    + " [PRIVATE] "
                                    + username
                                    + ": "
                                    + privateMsg);

                    found = true;

                    break;
                }
            }

            if (!found) {

                output.println(
                        "User not found.");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void joinRoom(
            String roomName) {

        currentRoom.removeClient(this);

        currentRoom =
                RoomManager.getRoom(
                        roomName);

        currentRoom.addClient(this);

        sendMessage(
                "Joined room: "
                        + roomName);
    }

    @Override

    public void run() {

        String message;

        try {

            while ((message =
                    input.readLine()) != null) {

                boolean isCommand =
                        CommandHandler.handleCommand(
                                message,
                                this);

                if (!isCommand) {

                    Message msg =
                            new Message(
                                    username,
                                    message);

                    MessageDAO.saveMessage(msg);

                    currentRoom.broadcastMessage(
                            msg.toString(),
                            this);
                }
            }

        } catch (Exception e) {

            closeEverything();
        }
    }

    public void removeClient() {

        clients.remove(this);

        currentRoom.removeClient(this);

        currentRoom.broadcastMessage(
                username + " left the chat!",
                this);

        System.out.println(
                username + " disconnected.");
    }

    public void closeEverything() {

        removeClient();

        try {

            if (input != null) {

                input.close();
            }

            if (output != null) {

                output.close();
            }

            if (socket != null) {

                socket.close();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}