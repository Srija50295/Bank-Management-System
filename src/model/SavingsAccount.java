package model;

public class SavingsAccount extends BankAccount {
    public static final double MINIMUM_BALANCE = 1000.0;

    public SavingsAccount(long accountNumber, Customer customer, double initialDeposit) {
        super(accountNumber, customer, initialDeposit);
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return getBalance() - amount >= MINIMUM_BALANCE;
    }

    @Override
    public String getAccountType() { return "Savings"; }

    @Override
    public String getAccountRules() {
        return "Minimum balance: Rs. " + String.format("%.2f", MINIMUM_BALANCE);
    }
}
