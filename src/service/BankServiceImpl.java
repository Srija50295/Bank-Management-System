package service;

import java.util.LinkedHashMap;
import java.util.Map;
import model.BankAccount;
import model.Customer;
import model.SavingsAccount;
import model.CurrentAccount;
import model.Transaction;

public class BankServiceImpl implements BankService {
    private final Map<Long, BankAccount> accounts = new LinkedHashMap<>();
    private int nextCustomerId = 1;
    private long nextAccountNumber = 100001;

    @Override
    public boolean accountExists(long accountNumber) {
        return accounts.containsKey(accountNumber);
    }

    private boolean validMobile(String mobile) {
        return mobile != null && mobile.matches("[6-9][0-9]{9}");
    }

    private boolean validEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    @Override
    public void createAccount(String name, String mobile, String email,
                              String accountType, double initialDeposit) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Customer name cannot be empty!");
            return;
        }
        if (!validMobile(mobile)) {
            System.out.println("Invalid mobile number! It must contain 10 digits and start with 6, 7, 8, or 9.");
            return;
        }
        if (!validEmail(email)) {
            System.out.println("Invalid email address!");
            return;
        }
        if (initialDeposit <= 0 || Double.isNaN(initialDeposit) || Double.isInfinite(initialDeposit)) {
            System.out.println("Invalid initial deposit amount!");
            return;
        }

        Customer customer = new Customer(nextCustomerId++, name.trim(), mobile, email.trim());
        BankAccount account;
        if ("savings".equalsIgnoreCase(accountType)) {
            if (initialDeposit < SavingsAccount.MINIMUM_BALANCE) {
                System.out.println("Savings account requires a minimum initial deposit of Rs. 1000.");
                return;
            }
            account = new SavingsAccount(nextAccountNumber++, customer, initialDeposit);
        } else if ("current".equalsIgnoreCase(accountType)) {
            account = new CurrentAccount(nextAccountNumber++, customer, initialDeposit);
        } else {
            System.out.println("Invalid account type! Choose Savings or Current.");
            return;
        }

        accounts.put(account.getAccountNumber(), account);
        System.out.println("\\nAccount created successfully!");
        printAccount(account);
    }

    @Override
    public void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("\\n---------------- ALL ACCOUNTS ----------------");
        for (BankAccount account : accounts.values()) {
            printAccount(account);
        }
    }

    @Override
    public void searchAccount(long accountNumber) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        printAccount(account);
    }

    @Override
    public boolean deposit(long accountNumber, double amount) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null || !validAmount(amount)) {
            System.out.println(account == null ? "Account not found!" : "Invalid deposit amount!");
            return false;
        }
        account.credit(amount);
        addTransaction(account, "DEPOSIT", amount, "Cash deposit");
        System.out.printf("Deposit successful! Available balance: Rs. %.2f%n", account.getBalance());
        return true;
    }

    @Override
    public boolean withdraw(long accountNumber, double amount) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return false;
        }
        if (!validAmount(amount)) {
            System.out.println("Invalid withdrawal amount!");
            return false;
        }
        if (!account.debit(amount)) {
            System.out.println("Insufficient balance or account withdrawal limit exceeded!");
            return false;
        }
        addTransaction(account, "WITHDRAW", amount, "Cash withdrawal");
        System.out.printf("Withdrawal successful! Available balance: Rs. %.2f%n", account.getBalance());
        return true;
    }

    @Override
    public boolean transferMoney(long fromAccount, long toAccount, double amount) {
        BankAccount sender = accounts.get(fromAccount);
        BankAccount receiver = accounts.get(toAccount);

        if (sender == null || receiver == null) {
            System.out.println("Invalid sender or receiver account number!");
            return false;
        }
        if (fromAccount == toAccount) {
            System.out.println("Transfer failed! Sender and receiver accounts cannot be the same.");
            return false;
        }
        if (!validAmount(amount)) {
            System.out.println("Invalid transfer amount!");
            return false;
        }
        if (!sender.debit(amount)) {
            System.out.println("Insufficient balance or account withdrawal limit exceeded!");
            return false;
        }

        receiver.credit(amount);
        addTransaction(sender, "TRANSFER OUT", amount, "Transferred to account " + toAccount);
        addTransaction(receiver, "TRANSFER IN", amount, "Received from account " + fromAccount);
        System.out.println("Money transferred successfully!");
        System.out.printf("Sender balance: Rs. %.2f%n", sender.getBalance());
        System.out.printf("Receiver balance: Rs. %.2f%n", receiver.getBalance());
        return true;
    }

    @Override
    public void viewBalance(long accountNumber) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        System.out.printf("Account Number: %d%nAvailable Balance: Rs. %.2f%n",
                accountNumber, account.getBalance());
    }

    @Override
    public void viewTransactionHistory(long accountNumber) {
        BankAccount account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        if (account.getTransactions().isEmpty()) {
            System.out.println("No transactions found for this account.");
            return;
        }
        System.out.println("\\n---------------- TRANSACTION HISTORY ----------------");
        System.out.printf("%-12s %-17s %-35s %s%n", "TYPE", "AMOUNT", "DESCRIPTION", "DATE & TIME");
        for (Transaction transaction : account.getTransactions()) {
            System.out.println(transaction);
        }
    }

    private boolean validAmount(double amount) {
        return amount > 0 && Double.isFinite(amount);
    }

    private void addTransaction(BankAccount account, String type, double amount, String description) {
        account.addTransaction(new Transaction(type, amount, description));
    }

    private void printAccount(BankAccount account) {
        Customer customer = account.getCustomer();
        System.out.println("----------------------------------------------");
        System.out.println("Customer ID    : " + customer.getCustomerId());
        System.out.println("Customer Name  : " + customer.getName());
        System.out.println("Mobile Number  : " + customer.getMobile());
        System.out.println("Email          : " + customer.getEmail());
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Account Type   : " + account.getAccountType());
        System.out.printf("Balance        : Rs. %.2f%n", account.getBalance());
        System.out.println(account.getAccountRules());
        System.out.println("----------------------------------------------");
    }
}
