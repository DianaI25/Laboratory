package repository;

import entity.User;
import manager.DatabaseConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private static String INSERT_USER_QUERY = "INSERT INTO users (username, password) VALUES (?, ?)";
    private static String SELECT_ALL_USERS_QUERY = "SELECT * FROM users";

    private static User[] users = {
            new User("User1", "password1"),
            new User("User2", "password2"),
            new User("User3", "password3")
    };

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();

        try (Connection conn = DatabaseConnectionManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_USERS_QUERY)) {

            while (rs.next()) {
                User user = new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password")
                );
                users.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }

    public void insertUser(String username, String userPassword) {
        try (Connection conn = DatabaseConnectionManager.getConnection();
             PreparedStatement statement = conn.prepareStatement(INSERT_USER_QUERY)) {

            statement.setString(1, username);
            statement.setString(2, userPassword);
            statement.executeUpdate();

            System.out.println("User was inserted successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
