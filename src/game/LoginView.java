package game;

import game.User;
import interfaces.Theme;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.util.concurrent.Flow;

public class LoginView {
    private final JDialog dialog;
    private User user;
    private JTextField nameField;

    public LoginView(JFrame parent)
    {
        // Setup the frame for a user login
        dialog = new JDialog(parent, true); // we want this to be modal where the user has to enter a name before continuing
        // Sets the layout of the overall frame to be border
        dialog.setLayout(new BorderLayout());
        dialog.setBackground(Theme.BACKGROUND_COLOR);

        initializeHeader();
        initializeComponents();

        // Pack the frame this will make it take up the biggest space available
        dialog.pack();
        dialog.setLocationRelativeTo(parent);
    }

    public void show()
    {
        dialog.setVisible(true);
    }

    public void close()
    {
        dialog.dispose();
    }

    public JTextField getNameField()
    {
        return this.nameField;
    }

    private void initializeHeader()
    {
        JPanel welcomePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        welcomePanel.setBackground(Theme.BACKGROUND_COLOR);
        welcomePanel.setOpaque(true);
        JLabel label = new JLabel();
        label.setText("Welcome To Wordle!");
        label.setForeground(Theme.TEXT_COLOR);
        label.setFont(Theme.TEXT_FONT);

        welcomePanel.add(label);
        dialog.add(welcomePanel, BorderLayout.NORTH);
    }

    private void initializeComponents()
    {
        JPanel main = new JPanel(new FlowLayout(FlowLayout.CENTER));
        main.setBackground(Theme.BACKGROUND_COLOR);
        main.setOpaque(true);

        JPanel nameEntryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        nameEntryPanel.setBackground(Theme.BACKGROUND_COLOR);
        nameEntryPanel.setOpaque(true);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setFont(Theme.TEXT_FONT);
        nameLabel.setForeground(Theme.TEXT_COLOR);
        nameEntryPanel.add(nameLabel);

        nameField = new JTextField();
        nameField.setColumns(10);
        nameField.setBackground(Theme.BACKGROUND_COLOR);
        nameField.setForeground(Theme.TEXT_COLOR);
        nameField.setFont(Theme.TEXT_FONT);
        nameField.setOpaque(true);
        nameEntryPanel.add(nameField);
        main.add(nameEntryPanel);

        dialog.add(main, BorderLayout.CENTER);
    }
}
