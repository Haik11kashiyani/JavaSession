package com.tss.test;

import com.tss.entitys.BankAccount;
import com.tss.entitys.BankCurrent;
import com.tss.entitys.BankSavings;
import com.tss.entitys.PaymentDetails;

import java.util.Scanner;

import static com.tss.Validation.ValidationForAll.inputInteger;
import static com.tss.Validation.ValidationForAll.inputString;


public class Bank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount userAccount;

        System.out.println("Enter the account details");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        double openingBalance;
        while (true) {
            System.out.print("Enter the account opening balance (minimum 500): ");
            openingBalance = scanner.nextDouble();
            if (openingBalance < 500) {
                System.out.println("You cannot enter less than 500.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.println("Choose account type:");
            System.out.println("1. Savings");
            System.out.println("2. Current");
            int accountType = scanner.nextInt();

            if (accountType == 1) {
                userAccount = new BankSavings(name, openingBalance, upiId, digitalWalletId, ifscCode, creditCard, creditCardCvv, debitCard,  debitCardCvv);
                break;
            } else if (accountType == 2) {
                userAccount = new BankCurrent(name, openingBalance, upiId, digitalWalletId, ifscCode, creditCard, creditCardCvv, debitCard,  debitCardCvv);
                break;
            } else {
                System.out.println("Invalid input. Please choose 1 or 2.");
            }
        }

        int choice;
        do {
            System.out.println("\nChoose operation:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance");
            System.out.println("4. Print information");
            System.out.println("5. Exit");
            choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Enter the amount to deposit: ");
                double amount = scanner.nextDouble();
                userAccount.deposit(amount);
                System.out.println("Current balance: " + ((PaymentDetails) userAccount).getBalance());
            } else if (choice == 2) {
                while (true) {
                    System.out.println("enter the payment type :");
                    System.out.println("1. upi\n2. credit card\n3. debit card\n4. net banking\n5. digital wallet\n6. exit");

                    int choicePayment= inputInteger();
                    if (choice == 6) {
                        System.out.println("Exiting payment menu.");
                        break;
                    }
                    if (choice < 1 || choice > 6) {
                        System.out.println("Invalid choice.");
                        continue;
                    }

                    PaymentDetails details = new PaymentDetails();
                    boolean invalid = false;

                    switch (choicePayment) {
                        case 1: // UPI
                            System.out.println("Enter UPI id:");
                            details.setUpiId(inputString());
                            invalid = validator.upiValidation(details.getUpiId());
                            break;

                        case 2: // Credit card
                            System.out.println("Enter credit card number:");
                            details.setCreditCardNumber((long) inputInteger());
                            System.out.println("Enter CVV:");
                            details.setCvv(inputInteger());
                            invalid = validator.creditCardValidation((int) details.getCreditCardNumber(), details.getCvv());
                            break;

                        case 3: // Debit card
                            System.out.println("Enter debit card number:");
                            details.setDebitCardNumber((long) inputInteger());
                            System.out.println("Enter CVV:");
                            details.setCvv(inputInteger());
                            invalid = validator.debitCardValidation(details.getCvv(), (int) details.getDebitCardNumber());
                            break;

                        case 4: // Net banking
                            System.out.println("Enter account number:");
                            details.setAccountNumber(inputInteger());
                            System.out.println("Enter IFSC code:");
                            details.setIfscCode(inputString());
                            invalid = validator.netBankingValidation(details.getIfscCode(), details.getAccountNumber());
                            break;

                        case 5: // Wallet
                            System.out.println("Enter wallet id:");
                            details.setWalletId(inputInteger());
                            invalid = validator.digitalWalletValidation(details.getWalletId());
                            break;
                    }

                    if (invalid) {
                        System.out.println("Invalid details.");
                    } else {
                        System.out.println("Transaction done.");
                    }
                }
            }
                System.out.print("Enter the amount to withdraw: ");
                double amount = scanner.nextDouble();
                if (userAccount.withdraw(amount)) {
                    System.out.println("Withdraw successful. Current balance: " + userAccount.getBalance());
                }
            } else if (choice == 3) {
                System.out.println("Current balance: " + ((PaymentDetails) userAccount).getBalance());
            } else if (choice == 4) {
                ((PaymentDetails) userAccount).printAll();
            } else if (choice == 5) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Enter a valid choice.");
            }
        } while (choice != 5);

        scanner.close();
    }
}
