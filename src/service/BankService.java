package service;

public interface BankService {
    boolean accountExists(long accountNumber);
    void createAccount(String name, String mobile, String email, String accountType, double initialDeposit);
    void viewAllAccounts();
    void searchAccount(long accountNumber);
    boolean deposit(long accountNumber, double amount);
    boolean withdraw(long accountNumber, double amount);
    boolean transferMoney(long fromAccount, long toAccount, double amount);
    void viewBalance(long accountNumber);
    void viewTransactionHistory(long accountNumber);
}
