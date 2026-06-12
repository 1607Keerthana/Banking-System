package com.bankingsystem.models;

import java.util.ArrayList;

public abstract class BankAccount {

    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected ArrayList<Transaction> transactions;

    public BankAccount(String accountNumber,
                       String accountHolder,
                       double balance) {

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        transactions = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        if(amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
    }

    public abstract void withdraw(double amount);

    public void transfer(BankAccount receiver,
                         double amount) {

        withdraw(amount);
        receiver.deposit(amount);

        transactions.add(
                new Transaction(
                        "Transfer To " +
                                receiver.accountNumber,
                        amount));
    }

    public void getStatement() {

        System.out.println("\nAccount : " +
                accountNumber);

        for(Transaction t : transactions) {
            System.out.println(t);
        }

        System.out.println("Balance : Rs." + balance);
    }
}