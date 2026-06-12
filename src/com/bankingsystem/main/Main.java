package com.bankingsystem.main;

import com.bankingsystem.models.*;
import com.bankingsystem.services.Bank;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {

            System.out.println("\n===================================");
            System.out.println("        BANKING SYSTEM");
            System.out.println("===================================");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Money");
            System.out.println("6. View Account Statement");
            System.out.println("7. Check Balance");
            System.out.println("8. Exit");
            System.out.print("\nEnter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String sName = sc.nextLine();

                    String sAccNo = bank.generateAccountNumber();

                    SavingsAccount sa =
                            new SavingsAccount(sAccNo, sName, 1000);

                    bank.addAccount(sa);

                    System.out.println("Savings Account Created Successfully!");
                    System.out.println("Account Number: " + sAccNo);
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String cName = sc.nextLine();

                    String cAccNo = bank.generateAccountNumber();

                    CurrentAccount ca =
                            new CurrentAccount(cAccNo, cName, 1000);

                    bank.addAccount(ca);

                    System.out.println("Current Account Created Successfully!");
                    System.out.println("Account Number: " + cAccNo);
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String dAcc = sc.next();

                    BankAccount dAccount = bank.getAccount(dAcc);

                    if (dAccount == null) {
                        System.out.println("Account Not Found!");
                        break;
                    }

                    System.out.print("Enter Amount: ");
                    double deposit = sc.nextDouble();

                    dAccount.deposit(deposit);

                    System.out.println("Amount Deposited Successfully!");
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String wAcc = sc.next();

                    BankAccount wAccount = bank.getAccount(wAcc);

                    if (wAccount == null) {
                        System.out.println("Account Not Found!");
                        break;
                    }

                    System.out.print("Enter Amount: ");
                    double withdraw = sc.nextDouble();

                    wAccount.withdraw(withdraw);
                    break;

                case 5:
                    System.out.print("Sender Account Number: ");
                    String fromAcc = sc.next();

                    System.out.print("Receiver Account Number: ");
                    String toAcc = sc.next();

                    BankAccount sender = bank.getAccount(fromAcc);
                    BankAccount receiver = bank.getAccount(toAcc);

                    if (sender == null || receiver == null) {
                        System.out.println("Invalid Account Number!");
                        break;
                    }

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    sender.transfer(receiver, amount);

                    System.out.println("Transfer Completed!");
                    break;

                case 6:
                    System.out.print("Enter Account Number: ");
                    String stAcc = sc.next();

                    BankAccount stAccount = bank.getAccount(stAcc);

                    if (stAccount == null) {
                        System.out.println("Account Not Found!");
                        break;
                    }

                    stAccount.getStatement();
                    break;

                case 7:
                    System.out.print("Enter Account Number: ");
                    String bAcc = sc.next();

                    BankAccount bAccount = bank.getAccount(bAcc);

                    if (bAccount == null) {
                        System.out.println("Account Not Found!");
                        break;
                    }

                    System.out.println("Current Balance: Rs." +
                            bAccount.getBalance());
                    break;

                case 8:
                    System.out.println("Thank You For Using Banking System!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}