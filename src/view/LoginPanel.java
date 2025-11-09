package view;

import manager.LoginManager;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {
    public JButton loginButton;
    public JPasswordField passwordField;
    public JTextField usernameField;
    private LoginManager loginManager;

    public LoginPanel() {
        LoginManager loginManager = new LoginManager();
        this.passwordField = new JPasswordField();
        this.usernameField = new JTextField();

        this.setLayout(new GridLayout(3, 2));
        this.setBackground(Color.PINK);
        this.add(new JLabel("Username:"));
        usernameField.setBackground(Color.PINK);
        passwordField.setBackground(Color.PINK);
        this.add(usernameField);
        this.add(new JLabel("Password:"));
        this.add(this.passwordField);
        this.add(new JLabel(""));
        this.loginButton = new JButton("Log In");
        this.add(loginButton);
    }

    public JButton getLoginButton() {
        return this.loginButton;
    }

    public void isLoginSuccessful() throws IllegalAccessException {
            loginManager.login(this.usernameField.getText(),  this.passwordField.getText());
    }
}
