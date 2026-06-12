package com.bankingsystem.services;

import com.bankingsystem.models.*;

import java.util.HashMap;

public class Bank {

    private HashMap<String,
            BankAccount> accounts =
            new HashMap<>();

    private int count = 1001;

    public String generateAccountNumber() {
        return "ACC" + count++;
    }

    public void addAccount(
            BankAccount account) {

        accounts.put(
                account.getAccountNumber(),
                account);
    }

    public BankAccount getAccount(
            String accNo) {

        return accounts.get(accNo);
    }
}