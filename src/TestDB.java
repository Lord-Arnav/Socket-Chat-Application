import java.sql.Connection;

public class TestDB {

    public static void main(String[] args) {

        Connection connection =
                DatabaseConnection.getConnection();

        if (connection != null) {

            System.out.println(
                    "Database connected successfully!");

        } else {

            System.out.println(
                    "Database connection failed!");

        }
    }
}