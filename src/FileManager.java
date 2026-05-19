import java.io.*;
import java.nio.file.*;
import java.util.*;
import javax.swing.*;

public class FileManager {

    private static final String DATA_FOLDER = "data";
    private static final String ACCOUNT_FILE = DATA_FOLDER + "/accounts.txt";
    private static final String TRANSACTION_FILE = DATA_FOLDER + "/transactions.txt";

    static {
        try {

            Files.createDirectories(Paths.get(DATA_FOLDER));

            File accountFile = new File(ACCOUNT_FILE);
            File transactionFile = new File(TRANSACTION_FILE);

            if (!accountFile.exists()) {
                accountFile.createNewFile();
            }

            if (!transactionFile.exists()) {
                transactionFile.createNewFile();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

   public static void saveAccount(Account account) {

    try {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File("data/accounts.txt");

        if (!file.exists()) {
            file.createNewFile();
        }

        FileWriter fw = new FileWriter(file, true);
        BufferedWriter bw = new BufferedWriter(fw);

        bw.write(account.toString());
        bw.newLine();

        bw.close();
        fw.close();

        System.out.println("Account Saved Successfully");

    } catch (Exception e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(null,
                "Error Saving Account");
    }
}

    public static List<Account> getAccounts() {

        List<Account> accounts = new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(new FileReader(ACCOUNT_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length < 9) {
                    continue;
                }

                Account account = new Account(
                        data[0],
                        data[1],
                        data[2],
                        data[3],
                        data[4],
                        data[5],
                        data[6],
                        Double.parseDouble(data[7]),
                        data[8]
                );

                accounts.add(account);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return accounts;
    }

    public static Account login(String accountNumber, String pin) {

        List<Account> accounts = getAccounts();

        for (Account account : accounts) {

            if (account.getAccountNumber().trim().equals(accountNumber.trim())
                    && account.getPin().trim().equals(pin.trim())) {

                return account;
            }
        }

        return null;
    }

    public static void updateAccounts(List<Account> accounts) {

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(ACCOUNT_FILE))) {

            for (Account acc : accounts) {

                bw.write(acc.toString());
                bw.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveTransaction(Transaction transaction) {

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(TRANSACTION_FILE, true))) {

            bw.write(transaction.toString());
            bw.newLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> getTransactions(String accountNumber) {

        List<String> transactions = new ArrayList<>();

        try (BufferedReader br =
                     new BufferedReader(new FileReader(TRANSACTION_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.startsWith(accountNumber + ",")) {
                    transactions.add(line);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return transactions;
    }
}