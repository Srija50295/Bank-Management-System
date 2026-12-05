package main;

import java.util.Scanner;
import service.BankService;
import service.BankServiceImpl;

public class BankApplication {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BankService bankService = new BankServiceImpl();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> bankService.viewAllAccounts();
                case 3 -> bankService.searchAccount(readExistingAccount("Enter account number: "));
                case 4 -> depositMoney();
                case 5 -> withdrawMoney();
                case 6 -> transferMoney();
                case 7 -> bankService.viewBalance(readExistingAccount("Enter account number: "));
                case 8 -> bankService.viewTransactionHistory(readExistingAccount("Enter account number: "));
                case 9 -> {
                    System.out.println("Thank you for using Bank Management System!");
                    running = false;
                }
                default -> System.out.println("Invalid choice! Please select between 1 and 9.");
            }
            if (running) System.out.println();
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("==============================================");
        System.out.println("             BANK MANAGEMENT SYSTEM");
        System.out.println("==============================================");
        System.out.println("1. Create Account");
        System.out.println("2. View All Accounts");
        System.out.println("3. Search Account");
        System.out.println("4. Deposit Money");
        System.out.println("5. Withdraw Money");
        System.out.println("6. Transfer Money");
        System.out.println("7. Check Balance");
        System.out.println("8. Transaction History");
        System.out.println("9. Exit");
        System.out.println("==============================================");
    }

    private static void createAccount() {
        System.out.println("\\n------------ CREATE ACCOUNT ------------");
        String name;
        do {
            System.out.print("Enter Customer Name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) System.out.println("Customer name cannot be empty!");
        } while (name.isEmpty());

        String mobile;
        do {
            System.out.print("Enter Mobile Number: ");
            mobile = scanner.nextLine().trim();
            if (!mobile.matches("[6-9][0-9]{9}")) {
                System.out.println("Invalid mobile number!");
                System.out.println("Mobile number must contain exactly 10 digits and start with 6, 7, 8, or 9.");
            }
        } while (!mobile.matches("[6-9][0-9]{9}"));

        String email;
        do {
            System.out.print("Enter Email ID: ");
            email = scanner.nextLine().trim();
            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                System.out.println("Invalid email address! Please enter a valid email.");
            }
        } while (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"));

        String type;
        do {
            System.out.print("Enter Account Type (Savings/Current): ");
            type = scanner.nextLine().trim();
            if (!type.equalsIgnoreCase("savings") && !type.equalsIgnoreCase("current")) {
                System.out.println("Invalid account type! Enter Savings or Current.");
            }
        } while (!type.equalsIgnoreCase("savings") && !type.equalsIgnoreCase("current"));

        double amount;
        do {
            amount = readDouble("Enter Initial Deposit Amount: ");
            if (amount <= 0 || !Double.isFinite(amount)) {
                System.out.println("Invalid deposit amount! Amount must be greater than zero.");
            } else if (type.equalsIgnoreCase("savings") && amount < 1000) {
                System.out.println("Savings account requires a minimum initial deposit of Rs. 1000.");
            }
        } while (amount <= 0 || !Double.isFinite(amount) || (type.equalsIgnoreCase("savings") && amount < 1000));

        bankService.createAccount(name, mobile, email, type, amount);
    }

    private static void depositMoney() {
        long account = readExistingAccount("Enter account number: ");
        double amount;
        do {
            amount = readDouble("Enter deposit amount: ");
            if (amount <= 0 || !Double.isFinite(amount)) System.out.println("Invalid deposit amount!");
        } while (amount <= 0 || !Double.isFinite(amount));
        bankService.deposit(account, amount);
    }

    private static void withdrawMoney() {
        long account = readExistingAccount("Enter account number: ");
        double amount;
        boolean success;
        do {
            amount = readDouble("Enter withdrawal amount: ");
            if (amount <= 0 || !Double.isFinite(amount)) {
                System.out.println("Invalid withdrawal amount!");
                success = false;
            } else {
                success = bankService.withdraw(account, amount);
            }
        } while (!success);
    }

    private static void transferMoney() {
        long from;
        do {
            from = readLong("Enter sender account number: ");
            if (!bankService.accountExists(from)) System.out.println("Sender account not found! Try again.");
        } while (!bankService.accountExists(from));

        long to;
        do {
            to = readLong("Enter receiver account number: ");
            if (to == from) System.out.println("Sender and receiver accounts cannot be the same!");
            else if (!bankService.accountExists(to)) System.out.println("Receiver account not found! Try again.");
        } while (to == from || !bankService.accountExists(to));

        double amount;
        boolean success;
        do {
            amount = readDouble("Enter transfer amount: ");
            if (amount <= 0 || !Double.isFinite(amount)) {
                System.out.println("Invalid transfer amount!");
                success = false;
            } else {
                success = bankService.transferMoney(from, to, amount);
            }
        } while (!success);
    }

    private static long readExistingAccount(String prompt) {
        long number;
        do {
            number = readLong(prompt);
            if (!bankService.accountExists(number)) System.out.println("Account not found! Please enter a valid account number.");
        } while (!bankService.accountExists(number));
        return number;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try { return Integer.parseInt(value); }
            catch (NumberFormatException e) { System.out.println("Invalid input! Please enter a number."); }
        }
    }

    private static long readLong(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try { return Long.parseLong(value); }
            catch (NumberFormatException e) { System.out.println("Invalid account number! Please enter digits only."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try { return Double.parseDouble(value); }
            catch (NumberFormatException e) { System.out.println("Invalid amount! Please enter a numeric value."); }
        }
    }
}
