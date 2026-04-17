package model;

import java.util.concurrent.atomic.AtomicInteger;

public class BankAccount {
    private static final AtomicInteger counter = new AtomicInteger(1);
    private int id;
    private String iban;
    private double balance;
    private boolean active;

    public BankAccount() {
        this.id = counter.getAndIncrement();
    }

    public BankAccount(String iban, double balance, boolean active) {
        this.id = counter.getAndIncrement();
        setIban(iban);
        setBalance(balance);
        setActive(active);
    }

    public int getId() { return id; }

    public String getIban() { return iban; }
    public void setIban(String iban) {
        if (iban != null && iban.matches("[A-Z]{2}[0-9]{2}[A-Z0-9]{11,30}"))
            this.iban = iban;
        else
            this.iban = "LV00BANK0000000000";
    }

    public double getBalance() { return balance; }
    public void setBalance(double balance) {
        if (balance >= 0) this.balance = balance;
        else this.balance = 0;
    }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return "Account#" + id + " | " + iban + " | Balance: " + balance + " EUR | Active: " + active;
    }
}

