package com.bankingsystem.models;

public class SavingsAccount
        extends BankAccount {

    private final double MIN_BALANCE = 500;

    public SavingsAccount(String accNo,
                          String holder,
                          double balance) {

        super(accNo, holder, balance);
    }

    @Override
    public void withdraw(double amount) {

        if(amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        if(balance - amount < MIN_BALANCE) {

            System.out.println(
                    "Minimum balance violation");
            return;
        }

        balance -= amount;

        transactions.add(
                new Transaction(
                        "Withdraw",
                        amount));
    }
}