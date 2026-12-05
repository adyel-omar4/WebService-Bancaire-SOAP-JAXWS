package ws;

import java. util. Date;

public class BankAccount {
    public BankAccount() {
    }

    public BankAccount(int accountId, double balance, Date createdAt) {
        this.accountId = accountId;
        this.balance = balance;
        this.createdAt = createdAt;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    private int accountId;
    private double balance;
    private Date createdAt;
}
