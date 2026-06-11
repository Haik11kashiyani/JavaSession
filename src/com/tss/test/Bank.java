package com.tss.test;

import com.tss.Service.ValidatePaymentDetails;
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
        ValidatePaymentDetails validator = new ValidatePaymentDetails();

        System.out.println("Enter the account details");
        BankAccount userAccount = createAccount(scanner);

        int choice;
        do {
            System.out.println("\nChoose operation:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Balance");
            System.out.println("4. Print information");
            System.out.println("5. Exit");
            choice = inputInteger();

            if (choice == 1) {
                System.out.print("Enter the amount to deposit: ");
                double amount = scanner.nextDouble();
                userAccount.deposit(amount);
                System.out.println("Current balance: " + userAccount.getBalance());
            } else if (choice == 2) {
                boolean validPayment = false;
                while (!validPayment) {
                    System.out.println("Enter the payment type:");
                    System.out.println("1. UPI\n2. Credit card\n3. Debit card\n4. Net banking\n5. Digital wallet\n6. Exit");

                    int choicePayment = inputInteger();
                    if (choicePayment == 6) {
                        System.out.println("Exiting payment menu.");
                        break;
                    }
                    if (choicePayment < 1 || choicePayment > 6) {
                        System.out.println("Invalid choice.");
                        continue;
                    }

                    PaymentDetails details = new PaymentDetails();
                    boolean invalid = false;
                    int accountNumber = 0;

                    switch (choicePayment) {
                        case 1: // UPI
                            System.out.println("Enter UPI id:");
                            details.setUpiId(inputString());
                            invalid = validator.upiValidation(details.getUpiId());
                            break;

                        case 2: // Credit card
                            System.out.println("Enter credit card number:");
                            details.setCreditCard((long) inputInteger());
                            System.out.println("Enter CVV:");
                            details.setCreditCardCvv(inputInteger());
                            invalid = validator.creditCardValidation((int) details.getCreditCard(), details.getCreditCardCvv());
                            break;

                        case 3: // Debit card
                            System.out.println("Enter debit card number:");
                            details.setDebitCard((long) inputInteger());
                            System.out.println("Enter CVV:");
                            details.setDebitCardCvv(inputInteger());
                            invalid = validator.debitCardValidation(details.getDebitCardCvv(), (int) details.getDebitCard());
                            break;

                        case 4: // Net banking
                            System.out.println("Enter account number:");
                            accountNumber = inputInteger();
                            System.out.println("Enter IFSC code:");
                            details.setIfscCode(inputString());
                            invalid = validator.netBankingValidation(details.getIfscCode(), accountNumber);
                            break;

                        case 5: // Wallet
                            System.out.println("Enter wallet id:");
                            details.setDigitalWalletId(inputInteger());
                            invalid = validator.digitalWalletValidation(details.getDigitalWalletId());
                            break;
                    }

                    if (invalid) {
                        System.out.println("Invalid details.");
                    } else {
                        System.out.println("Transaction done.");
                        validPayment = true;
                    }
                }

                if (validPayment) {
                    System.out.print("Enter the amount to withdraw: ");
                    double amount = scanner.nextDouble();
                    if (userAccount.withdraw(amount)) {
                        System.out.println("Withdraw successful. Current balance: " + userAccount.getBalance());
                    }
                }
            } else if (choice == 3) {
                System.out.println("Current balance: " + userAccount.getBalance());
            } else if (choice == 4) {
                userAccount.printAll();
            } else if (choice == 5) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Enter a valid choice.");
            }
        } while (choice != 5);

        scanner.close();
    }

    private static BankAccount createAccount(Scanner scanner) {
        System.out.print("Enter your name: ");
        String name = inputString();

        double openingBalance;
        while (true) {
            System.out.print("Enter the account opening balance (minimum 500): ");
            openingBalance = scanner.nextDouble();
            scanner.nextLine();
            if (openingBalance < 500) {
                System.out.println("You cannot enter less than 500.");
            } else {
                break;
            }
        }

        int accountType;
        while (true) {
            System.out.println("Choose account type:");
            System.out.println("1. Savings");
            System.out.println("2. Current");
            accountType = inputInteger();
            if (accountType == 1 || accountType == 2) {
                break;
            }
            System.out.println("Invalid input. Please choose 1 or 2.");
        }

        System.out.print("Enter UPI id: ");
        String upiId = inputString();


        System.out.print("Enter digital wallet id: ");
        int digitalWalletId = inputInteger();

        System.out.print("Enter IFSC code: ");
        String ifscCode = inputString();

        System.out.print("Enter credit card number: ");
        long creditCard = inputInteger();

        System.out.print("Enter credit card CVV: ");
        int creditCardCvv = inputInteger();

        System.out.print("Enter debit card number: ");
        long debitCard = inputInteger();

        System.out.print("Enter debit card CVV: ");
        int debitCardCvv = inputInteger();

        String accountTypeString = accountType == 1 ? "Savings" : "Current";

        if (accountType == 1) {
            return new BankSavings(0, name, openingBalance, accountTypeString,
                    upiId, digitalWalletId, ifscCode,
                    creditCard, creditCardCvv, debitCard, debitCardCvv);
        }

        return new BankCurrent(0, name, openingBalance, accountTypeString,
                upiId, digitalWalletId, ifscCode,
                creditCard, creditCardCvv, debitCard, debitCardCvv);
    }
}
