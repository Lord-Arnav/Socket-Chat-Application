import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MessageDAO {

    public static void saveMessage(Message message) {

        String query =
                "INSERT INTO messages " +
                "(sender, content, timestamp) " +
                "VALUES (?, ?, ?)";

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(query);

            statement.setString(
                    1,
                    message.getSender());

            statement.setString(
                    2,
                    message.getContent());

            statement.setTimestamp(
                    3,
                    java.sql.Timestamp.valueOf(
                            message.getTimestamp()));

            statement.executeUpdate();

            statement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    public static ArrayList<String> loadMessages() {

        ArrayList<String> messages =
                new ArrayList<>();

        String query =
                "SELECT * FROM messages";

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(query);

            ResultSet resultSet =
                    statement.executeQuery();

            while (resultSet.next()) {

                String sender =
                        resultSet.getString("sender");

                String content =
                        resultSet.getString("content");

                String timestamp =
                        resultSet.getTimestamp("timestamp")
                                .toString();

                String fullMessage =
                        "[" + timestamp + "] "
                        + sender
                        + ": "
                        + content;

                messages.add(fullMessage);

            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return messages;
    }
}