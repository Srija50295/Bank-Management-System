package model;

public class CurrentAccount extends BankAccount {
    public static final double OVERDRAFT_LIMIT = 5000.0;

    public CurrentAccount(long accountNumber, Customer customer, double initialDeposit) {
        super(accountNumber, customer, initialDeposit);
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return getBalance() - amount >= -OVERDRAFT_LIMIT;
    }

    @Override
    public String getAccountType() { return "Current"; }

    @Override
    public String getAccountRules() {
        return "Overdraft limit: Rs. " + String.format("%.2f", OVERDRAFT_LIMIT);
    }
}
