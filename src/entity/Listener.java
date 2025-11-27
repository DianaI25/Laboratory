package entity;

import java.util.List;

public class Listener {

    private int id;
    private String username;
    private String password;
    private List<Playlist> playlist;

    public Listener(int id, String username, String password) {
        this.username = username;
        this.password = password;
        this.id = id;
    }

    public Listener(String inputUsername, String inputPassword) {
        this.username = inputUsername;
        this.password = inputPassword;
    }

    /*
        getters are meant to help us use the private fields
     */
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    /*
        setters are meant to help us initialize/manipulate the class' fields
     */
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public static int changeUserPassword(Listener user, String inputOldPassword, String newPassword) {
        String oldPassword = user.getPassword();

        if (!user.getPassword().equals(inputOldPassword)) {
            System.out.println("The current password you provided is incorrect. Please provide your current correct password");

            return -1;
        }

        if (!newPassword.equals(oldPassword)) {
            user.setPassword(newPassword);
            System.out.println("Password changed successfully!");

            return 1;
        } else {
            System.out.println("Your new password can't be the same as the old one. Try again. ");
        }
        return -1;
    }
}
