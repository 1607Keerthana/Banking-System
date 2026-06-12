package com.bankingsystem.models;

public class CurrentAccount
        extends BankAccount {

    public CurrentAccount(String accNo,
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

        if(amount > balance) {

            System.out.println(
                    "Insufficient funds");
            return;
        }

        balance -= amount;

        transactions.add(
                new Transaction(
                        "Withdraw",
                        amount));
    }
}
