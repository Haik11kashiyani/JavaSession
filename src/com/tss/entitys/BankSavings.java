package com.tss.entitys;

public class BankSavings extends PaymentDetails implements BankAccount {

    private static final double MINIMUM_BALANCE = 500.00;

    public BankSavings(int id, String name, double balance, String accountType, String upiId, int digitalWalletId, String ifscCode, long creditCard, int creditCardCvv, long debitCard, int debitCardCvv) {
        super(id, name, balance, accountType, upiId, digitalWalletId, ifscCode, creditCard, creditCardCvv, debitCard, debitCardCvv);
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        setBalance(getBalance()+amount);

    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be positive.");
            return false;
        }

        if (getBalance() - amount < MINIMUM_BALANCE) {
            System.out.println("Withdraw declined. Savings account must keep at least " + MINIMUM_BALANCE);
            System.out.println("Current balance: " + getBalance());
            return false;
        }

        setBalance(getBalance()- amount);
        return true;
    }


}
