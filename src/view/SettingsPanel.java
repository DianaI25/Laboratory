package view;

import javax.swing.*;
import java.awt.*;

public class SettingsPanel extends JPanel {
    private JButton logoutButton;
    private JButton changePasswordButton;
    private JButton changeUsernameButton;

    public SettingsPanel() {
        this.setLayout(new GridLayout(3,3));
        this.setBackground(Color.BLUE);
        this.logoutButton = new JButton("Log out");
        this.changePasswordButton = new JButton("Change Password");
        this.changeUsernameButton = new JButton("Change Username");

        this.add(logoutButton);
        this.add(changeUsernameButton);
        this.add(changePasswordButton);
    }

    public JButton getLogoutButton() {
        return logoutButton;
    }

    public void setLogoutButton(JButton logoutButton) {
        this.logoutButton = logoutButton;
    }
}
