package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class BankAccount {
    private final long accountNumber;
    private final Customer customer;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    protected BankAccount(long accountNumber, Customer customer, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = initialDeposit;
    }

    public long getAccountNumber() { return accountNumber; }
    public Customer getCustomer() { return customer; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public void credit(double amount) {
        balance += amount;
    }

    public boolean debit(double amount) {
        if (amount <= 0 || !canWithdraw(amount)) return false;
        balance -= amount;
        return true;
    }

    protected abstract boolean canWithdraw(double amount);
    public abstract String getAccountType();
    public abstract String getAccountRules();
}
