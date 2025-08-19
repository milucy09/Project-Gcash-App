package GcashApp;

import java.io.*;
import java.util.*;

public class WalletService {
    private Map<String, User> users = new HashMap<>();
    private Map<String, List<Transaction>> transactionLogs = new HashMap<>();
    private User currentUser = null;

    private final String USER_FILE = "users.txt";

    public WalletService() {
        loadUsersFromFile();
    }

    // ===== REGISTER =====
    public boolean registerUser(String name, String cellphone, String pin) {
        if (users.containsKey(cellphone)) {
            System.out.println("❌ Cellphone number already registered!");
            return false;
        }
        User user = new User(name, cellphone, pin);
        users.put(cellphone, user);
        transactionLogs.put(cellphone, new ArrayList<>());
        saveUsersToFile();
        System.out.println("✅ Registered successfully for " + name);
        return true;
    }

    // ===== LOGIN =====
    public boolean login(String cellphone, String pin) {
        User user = users.get(cellphone);
        if (user != null && user.getPin().equals(pin)) {
            currentUser = user;
            System.out.println("✅ Login successful! Welcome " + user.getName());
            return true;
        }
        System.out.println("❌ Invalid credentials.");
        return false;
    }

    public void logout() {
        currentUser = null;
    }

    // ===== BALANCE =====
    public void viewBalance() {
        System.out.println("💰 Current Balance: ₱" + currentUser.getBalance());
    }

    // ===== CASH IN =====
    public void cashIn(double amount) {
        currentUser.setBalance(currentUser.getBalance() + amount);
        transactionLogs.get(currentUser.getCellphoneNumber())
                .add(new Transaction("CashIn", currentUser.getCellphoneNumber(), amount));
        saveUsersToFile();
        System.out.println("✅ Cash In successful!");
    }

    // ===== SEND MONEY =====
    public void sendMoney(String recipientPhone, double amount) {
        User recipient = users.get(recipientPhone);
        if (recipient == null) {
            System.out.println("❌ Recipient not found.");
            return;
        }
        if (currentUser.getBalance() < amount) {
            System.out.println("❌ Insufficient balance.");
            return;
        }

        currentUser.setBalance(currentUser.getBalance() - amount);
        recipient.setBalance(recipient.getBalance() + amount);

        transactionLogs.get(currentUser.getCellphoneNumber())
                .add(new Transaction(currentUser.getCellphoneNumber(), recipientPhone, amount));
        transactionLogs.get(recipientPhone)
                .add(new Transaction(currentUser.getCellphoneNumber(), recipientPhone, amount));

        saveUsersToFile();
        System.out.println("✅ Money sent to " + recipient.getName() + " (" + recipientPhone + ")");
    }

    // ===== TRANSACTION HISTORY =====
    public void showTransactionHistory() {
        List<Transaction> transactions = transactionLogs.get(currentUser.getCellphoneNumber());
        if (transactions == null || transactions.isEmpty()) {
            System.out.println("📭 No transactions yet.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        }
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    // ===== FILE OPERATIONS =====
    private void saveUsersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE))) {
            for (User user : users.values()) {
                writer.write(user.getName() + "," + user.getCellphoneNumber() + "," + user.getPin() + "," + user.getBalance());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("⚠ Error saving users: " + e.getMessage());
        }
    }

    private void loadUsersFromFile() {
        File file = new File(USER_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    String name = data[0];
                    String cellphone = data[1];
                    String pin = data[2];
                    double balance = Double.parseDouble(data[3]);

                    User user = new User(name, cellphone, pin);
                    user.setBalance(balance);
                    users.put(cellphone, user);
                    transactionLogs.put(cellphone, new ArrayList<>());
                }
            }
        } catch (IOException e) {
            System.out.println("⚠ Error loading users: " + e.getMessage());
        }
    }
}
