import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {

    public LoginPage() {

        setTitle("Bank Management System");

        setSize(500, 400);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBackground(new Color(240, 248, 255));

        // Heading
        JLabel heading = new JLabel("BANK MANAGEMENT SYSTEM");

        heading.setBounds(70, 30, 400, 30);

        heading.setFont(new Font("Arial", Font.BOLD, 22));

        panel.add(heading);

        // Account Number
        JLabel accLabel = new JLabel("Account Number");

        accLabel.setBounds(60, 100, 150, 30);

        accLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        panel.add(accLabel);

        JTextField accountField = new JTextField();

        accountField.setBounds(220, 100, 180, 30);

        panel.add(accountField);

        // PIN
        JLabel pinLabel = new JLabel("PIN");

        pinLabel.setBounds(60, 160, 150, 30);

        pinLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        panel.add(pinLabel);

        JPasswordField pinField = new JPasswordField();

        pinField.setBounds(220, 160, 180, 30);

        panel.add(pinField);

        // Login Button
        JButton loginBtn = new JButton("Login");

        loginBtn.setBounds(80, 250, 130, 40);

        loginBtn.setFont(new Font("Arial", Font.BOLD, 15));

        panel.add(loginBtn);

        // Create Account Button
        JButton registerBtn = new JButton("Create Account");

        registerBtn.setBounds(250, 250, 150, 40);

        registerBtn.setFont(new Font("Arial", Font.BOLD, 15));

        panel.add(registerBtn);

        // Login Action
        loginBtn.addActionListener(e -> {

            Account account = FileManager.login(
                    accountField.getText(),
                    new String(pinField.getPassword())
            );

            if (account != null) {

                new Dashboard(account);

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Account Number or PIN");
            }
        });

        // Register Action
        registerBtn.addActionListener(e -> new RegisterPage());

        add(panel);

        setVisible(true);
    }
}