package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginUI extends JFrame implements ActionListener {

    private LoginPanel loginPanel;
    private SettingsPanel settingsPanel;
    private JFrame frame;
    CardLayout cardLayout;
    JPanel mainPanel;

    public LoginUI() {
        frame = new JFrame("Log In Frame");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 130);
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        this.loginPanel = new LoginPanel();
        this.settingsPanel = new SettingsPanel();

        mainPanel.add(loginPanel, "LoginPanel");
        mainPanel.add(settingsPanel, "SettingsPanel");

        this.addActionListenerForLoginButton();
        this.addActionListenerForLogOutButton();

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    public void changePanel(String panelName) {
        this.cardLayout.show(this.mainPanel, panelName);
    }

    public void addActionListenerForLoginButton() {
        this.loginPanel.getLoginButton().addActionListener(e -> {
            try {
                loginPanel.isLoginSuccessful();
                changePanel("SettingsPanel");
            } catch (IllegalAccessException ex) {
                System.out.println(ex.getMessage());
                JOptionPane.showMessageDialog(null, "Incorrect Username or Password", "Fail",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public void addActionListenerForLogOutButton() {
        this.settingsPanel.getLogoutButton().addActionListener(e -> { changePanel("LoginPanel"); });
    }


    @Override
    public void actionPerformed(ActionEvent e) {

    }
}