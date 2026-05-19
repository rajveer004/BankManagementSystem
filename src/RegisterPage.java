import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class RegisterPage extends JFrame {

    public RegisterPage() {

        setTitle("Create Account");

        setSize(600, 650);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBackground(new Color(245, 250, 255));

        // Heading
        JLabel heading = new JLabel("CREATE NEW ACCOUNT");

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        heading.setBounds(140, 20, 350, 40);

        panel.add(heading);

        Font labelFont = new Font("Arial", Font.PLAIN, 16);

        // Full Name
        JLabel nameLabel = new JLabel("Full Name");

        nameLabel.setBounds(60, 90, 150, 30);

        nameLabel.setFont(labelFont);

        panel.add(nameLabel);

        JTextField nameField = new JTextField();

        nameField.setBounds(250, 90, 250, 30);

        panel.add(nameField);

        // Father Name
        JLabel fatherLabel = new JLabel("Father Name");

        fatherLabel.setBounds(60, 140, 150, 30);

        fatherLabel.setFont(labelFont);

        panel.add(fatherLabel);

        JTextField fatherField = new JTextField();

        fatherField.setBounds(250, 140, 250, 30);

        panel.add(fatherField);

        // Mobile
        JLabel mobileLabel = new JLabel("Mobile Number");

        mobileLabel.setBounds(60, 190, 150, 30);

        mobileLabel.setFont(labelFont);

        panel.add(mobileLabel);

        JTextField mobileField = new JTextField();

        mobileField.setBounds(250, 190, 250, 30);

        panel.add(mobileField);

        // Address
        JLabel addressLabel = new JLabel("Address");

        addressLabel.setBounds(60, 240, 150, 30);

        addressLabel.setFont(labelFont);

        panel.add(addressLabel);

        JTextField addressField = new JTextField();

        addressField.setBounds(250, 240, 250, 30);

        panel.add(addressField);

        // Aadhaar
        JLabel aadhaarLabel = new JLabel("Aadhaar Number");

        aadhaarLabel.setBounds(60, 290, 150, 30);

        aadhaarLabel.setFont(labelFont);

        panel.add(aadhaarLabel);

        JTextField aadhaarField = new JTextField();

        aadhaarField.setBounds(250, 290, 250, 30);

        panel.add(aadhaarField);

        // Account Type
        JLabel typeLabel = new JLabel("Account Type");

        typeLabel.setBounds(60, 340, 150, 30);

        typeLabel.setFont(labelFont);

        panel.add(typeLabel);

        String[] types = {"Saving", "Current"};

        JComboBox<String> typeBox = new JComboBox<>(types);

        typeBox.setBounds(250, 340, 250, 30);

        panel.add(typeBox);

        // Deposit
        JLabel depositLabel = new JLabel("Initial Deposit");

        depositLabel.setBounds(60, 390, 150, 30);

        depositLabel.setFont(labelFont);

        panel.add(depositLabel);

        JTextField depositField = new JTextField();

        depositField.setBounds(250, 390, 250, 30);

        panel.add(depositField);

        // PIN
        JLabel pinLabel = new JLabel("PIN");

        pinLabel.setBounds(60, 440, 150, 30);

        pinLabel.setFont(labelFont);

        panel.add(pinLabel);

        JPasswordField pinField = new JPasswordField();

        pinField.setBounds(250, 440, 250, 30);

        panel.add(pinField);

        // Button
        JButton createBtn = new JButton("Create Account");

        createBtn.setBounds(190, 530, 200, 45);

        createBtn.setFont(new Font("Arial", Font.BOLD, 16));

        panel.add(createBtn);

        // Button Action
        createBtn.addActionListener(e -> {

            try {

                if (nameField.getText().isEmpty()
                        || mobileField.getText().isEmpty()
                        || depositField.getText().isEmpty()
                        || pinField.getPassword().length == 0) {

                    JOptionPane.showMessageDialog(this,
                            "Please Fill All Required Fields");

                    return;
                }

                String accountNumber =
                        "ACC" + (10000 + new Random().nextInt(90000));

                Account account = new Account(
                        accountNumber,
                        nameField.getText(),
                        fatherField.getText(),
                        mobileField.getText(),
                        addressField.getText(),
                        aadhaarField.getText(),
                        typeBox.getSelectedItem().toString(),
                        Double.parseDouble(depositField.getText()),
                        new String(pinField.getPassword())
                );

                FileManager.saveAccount(account);

                JOptionPane.showMessageDialog(
                        this,
                        "Account Created Successfully\n\n" +
                                "Account Number: " + accountNumber
                );

                dispose();

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Invalid Input");
            }
        });

        add(panel);

        setVisible(true);
    }
}