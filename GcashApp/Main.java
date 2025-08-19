package GcashApp;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        WalletService service = new WalletService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            if (!service.isLoggedIn()) {
                System.out.println("============================");
                System.out.println(" 🔵 Welcome to GCash App ");
                System.out.println("============================");
                System.out.println("1.📝 Register");
                System.out.println("2.🔑 Login");
                System.out.println("3.🚪 Exit");
                System.out.print("➡️  Enter choice: ");

                int choice = 0;
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid input. Please enter a number (1-3).");
                    continue;
                }

                if (choice == 1) {
                    // ===== FULL NAME =====
                    String fullName;
                    while (true) {
                        System.out.print("Enter Full Name: ");
                        fullName = scanner.nextLine();
                        if (fullName.trim().isEmpty()) {
                            System.out.println("❌ Name cannot be empty.");
                        } else if (fullName.matches(".*\\d.*")) {
                            System.out.println("❌ Invalid name. Please enter letters only.");
                        } else {
                            break;
                        }
                    }

                    // ===== GCash NUMBER =====
                    String phoneNumber;
                    while (true) {
                        System.out.print("Enter GCash Number: ");
                        phoneNumber = scanner.nextLine();
                        if (!phoneNumber.matches("^09\\d{9}$")) {
                            System.out.println("❌ Invalid number. Must be 11 digits and start with 09.");
                        } else {
                            break;
                        }
                    }

                    // ===== PIN VALIDATION =====
                    String pin;
                    while (true) {
                        System.out.print("Set 4-digit PIN: ");
                        pin = scanner.nextLine();
                        if (!pin.matches("^\\d{4}$")) {
                            System.out.println("❌ Invalid PIN. Must be exactly 4 digits.");
                        } else {
                            break;
                        }
                    }

                    service.registerUser(fullName, phoneNumber, pin);

                } else if (choice == 2) {
                    // ===== LOGIN FLOW =====
                    String phoneNumber;
                    while (true) {
                        System.out.print("Enter GCash Number: ");
                        phoneNumber = scanner.nextLine();
                        if (!phoneNumber.matches("^09\\d{9}$")) {
                            System.out.println("❌ Invalid number. Must be 11 digits and start with 09.");
                        } else {
                            break;
                        }
                    }

                    String pin;
                    while (true) {
                        System.out.print("Enter PIN: ");
                        pin = scanner.nextLine();
                        if (!pin.matches("^\\d{4}$")) {
                            System.out.println("❌ Invalid PIN. Must be exactly 4 digits.");
                        } else {
                            break;
                        }
                    }

                    service.login(phoneNumber, pin);

                } else if (choice == 3) {
                    System.out.println("👋 Exiting...");
                    break;
                } else {
                    System.out.println("❌ Invalid choice. Try again.");
                }
            } else {
                // ===== LOGGED-IN MENU =====
                System.out.println("\n🔵 MAIN MENU");
                System.out.println("1.💳 View Balance");
                System.out.println("2.💵 Cash In");
                System.out.println("3.💸 Send Money");
                System.out.println("4.📈 Transaction History");
                System.out.println("5.🚪 Logout");
                System.out.print("➡️  Enter choice: ");

                int action = 0;
                try {
                    action = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("❌ Invalid input. Please enter a number (1-5).");
                    continue;
                }

                switch (action) {
                    case 1:
                        service.viewBalance();
                        break;
                    case 2:
                        System.out.print("Enter amount to Cash In: ");
                        try {
                            double cashIn = Double.parseDouble(scanner.nextLine());
                            service.cashIn(cashIn);
                        } catch (NumberFormatException e) {
                            System.out.println("❌ Invalid amount. Please enter a number.");
                        }
                        break;
                    case 3:
                        System.out.print("Enter recipient GCash Number: ");
                        String recipientPhone = scanner.nextLine();
                        System.out.print("Enter amount: ");
                        try {
                            double amount = Double.parseDouble(scanner.nextLine());
                            service.sendMoney(recipientPhone, amount);
                        } catch (NumberFormatException e) {
                            System.out.println("❌ Invalid amount. Please enter a number.");
                        }
                        break;
                    case 4:
                        service.showTransactionHistory();
                        break;
                    case 5:
                        service.logout();
                        System.out.println("🚪 Logged out.");
                        break;
                    default:
                        System.out.println("❌ Invalid choice.");
                }
            }
        }
        scanner.close();
    }
}