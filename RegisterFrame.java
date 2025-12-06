import javax.swing.*;
import java.awt.*;

public class RegisterFrame extends JFrame {
    private JTextField nameField, userIdField;
    private JPasswordField passwordField;
    private JButton registerButton, backButton;
    private UserDAO userDAO = new UserDAO();

    public RegisterFrame() {
        setTitle("Create New Account");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("User ID:"));
        userIdField = new JTextField();
        panel.add(userIdField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        registerButton = new JButton("Register");
        backButton = new JButton("Back");
        panel.add(registerButton);
        panel.add(backButton);
        add(panel);

        registerButton.addActionListener(e -> register());
        backButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void register() {
        String name = nameField.getText().trim();
        String userId = userIdField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (name.isEmpty() || userId.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields required!");
            return;
        }

        User user = new User(userId, name, password);
        if (userDAO.register(user)) {
            JOptionPane.showMessageDialog(this, "Registration Successful!");
            new LoginFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "User ID already exists!");
        }
    }
}
