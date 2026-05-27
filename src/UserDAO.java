import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import org.mindrot.jbcrypt.BCrypt;

public class UserDAO {

        public static boolean registerUser(User user) {

                String query = "INSERT INTO users(username, password) " +
                                "VALUES (?, ?)";

                try {

                        Connection connection = DatabaseConnection.getConnection();

                        PreparedStatement statement = connection.prepareStatement(query);

                        statement.setString(
                                        1,
                                        user.getUsername());

                        String hashedPassword = BCrypt.hashpw(
                                        user.getPassword(),
                                        BCrypt.gensalt());

                        statement.setString(
                                        2,
                                        hashedPassword);

                        statement.executeUpdate();

                        statement.close();
                        connection.close();

                        return true;

                } catch (Exception e) {

                        return false;

                }
        }

        public static boolean loginUser(
                        String username,
                        String password) {

                String query = "SELECT password FROM users " +
                                "WHERE username=?";

                try {

                        Connection connection = DatabaseConnection.getConnection();

                        PreparedStatement statement = connection.prepareStatement(query);

                        statement.setString(1, username);

                        ResultSet resultSet = statement.executeQuery();

                        if (resultSet.next()) {

                                String hashedPassword = resultSet.getString("password");

                                boolean matched = BCrypt.checkpw(
                                                password,
                                                hashedPassword);

                                resultSet.close();
                                statement.close();
                                connection.close();

                                return matched;
                        }

                        resultSet.close();
                        statement.close();
                        connection.close();

                } catch (Exception e) {

                        e.printStackTrace();

                }

                return false;
        }
}