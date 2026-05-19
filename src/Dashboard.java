
import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.List;

public class Dashboard extends JFrame {

    private Account currentAccount;
    private JLabel balanceLabel;

    public Dashboard(Account account) {

        currentAccount = account;

        setTitle("Dashboard");
        setSize(500, 500);
        setLayout(new GridLayout(8, 1, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel welcome = new JLabel("Welcome " + account.getFullName(), SwingConstants.CENTER);

        balanceLabel = new JLabel("Balance: ₹" + account.getBalance(), SwingConstants.CENTER);

        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton statementBtn = new JButton("Mini Statement");
        JButton changePinBtn = new JButton("Change PIN");
        JButton logoutBtn = new JButton("Logout");

        add(welcome);
        add(balanceLabel);
        add(depositBtn);
        add(withdrawBtn);
        add(statementBtn);
        add(changePinBtn);
        add(logoutBtn);

        depositBtn.addActionListener(e -> deposit());
        withdrawBtn.addActionListener(e -> withdraw());
        statementBtn.addActionListener(e -> statement());

        changePinBtn.addActionListener(e -> {
            String pin = JOptionPane.showInputDialog("Enter New PIN");
            currentAccount.setPin(pin);
            update();
            JOptionPane.showMessageDialog(this, "PIN Updated");
        });

        logoutBtn.addActionListener(e -> {
            new LoginPage();
            dispose();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void deposit() {

        try {

            double amount = Double.parseDouble(
                    JOptionPane.showInputDialog("Enter Amount")
            );

            currentAccount.setBalance(currentAccount.getBalance() + amount);

            FileManager.saveTransaction(
                    new Transaction(
                            currentAccount.getAccountNumber(),
                            "Deposit",
                            amount,
                            LocalDateTime.now().toString()
                    )
            );

            update();

            balanceLabel.setText("Balance: ₹" + currentAccount.getBalance());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Amount");
        }
    }

    private void withdraw() {

        try {

            double amount = Double.parseDouble(
                    JOptionPane.showInputDialog("Enter Amount")
            );

            if (amount > currentAccount.getBalance()) {
                JOptionPane.showMessageDialog(this, "Insufficient Balance");
                return;
            }

            currentAccount.setBalance(currentAccount.getBalance() - amount);

            FileManager.saveTransaction(
                    new Transaction(
                            currentAccount.getAccountNumber(),
                            "Withdraw",
                            amount,
                            LocalDateTime.now().toString()
                    )
            );

            update();

            balanceLabel.setText("Balance: ₹" + currentAccount.getBalance());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Amount");
        }
    }

    private void statement() {

        List<String> list = FileManager.getTransactions(currentAccount.getAccountNumber());

        JTextArea area = new JTextArea();

        for (String s : list) {
            area.append(s + "\n");
        }

        JOptionPane.showMessageDialog(this, new JScrollPane(area));
    }

    private void update() {

        List<Account> accounts = FileManager.getAccounts();

        for (Account acc : accounts) {

            if (acc.getAccountNumber().equals(currentAccount.getAccountNumber())) {
                acc.setBalance(currentAccount.getBalance());
                acc.setPin(currentAccount.getPin());
            }
        }

        FileManager.updateAccounts(accounts);
    }
}
