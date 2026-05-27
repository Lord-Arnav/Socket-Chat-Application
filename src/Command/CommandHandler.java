public class CommandHandler {

    public static boolean handleCommand(
            String message,
            ClientHandler client) {

        if (message.equals("/users")) {

            client.sendUserList();

            return true;

        }

        if (message.startsWith("/pm")) {

            client.privateMessage(message);

            return true;

        }
        if (message.startsWith("/join")) {

            String[] parts = message.split(" ", 2);

            if (parts.length < 2) {

                client.sendMessage(
                        "Usage: /join roomname");

                return true;
            }

            client.joinRoom(parts[1]);

            return true;
        }
        return false;
    }
}