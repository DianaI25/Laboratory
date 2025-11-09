package manager;

import java.sql.*;

public class DatabaseManager {

    public void createConnection() {
        String url = "jdbc:mysql://localhost:3306/example";
        String user = "root";
        String password = "root";

        String insertSql = "INSERT INTO users (id, username, password) VALUES (?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url, user, password)) {

            con.setAutoCommit(false); // manage transaction manually

            int id = 1;
            String username = "firstUser";
            String userPassword = "password";

            try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                ps.setInt(1, id);
                ps.setString(2, username);
                ps.setString(3, userPassword);

                int rows = ps.executeUpdate();
                if (rows == 1) {
                    con.commit();
                    System.out.println("Inserted successfully.");
                } else {
                    con.rollback();
                    System.out.println("Insertion failed, rolled back.");
                }
            } catch (SQLException e) {
                con.rollback();
                System.err.println("Insert error, rolled back: " + e.getMessage());
                e.printStackTrace();
            }

        } catch (SQLException e) {
            System.err.println("DB connection error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
