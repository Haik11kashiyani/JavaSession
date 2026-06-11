package com.tss.entitys;

public class PaymentDetails {
    private static int nextId = 1;

    private final int id;
    private String name;
    private double balance;
    private String accountType;
    private String upiId;
    private int digitalWalletId;
    private String ifscCode;
    private long creditCard;
    private int creditCardCvv;
    private long debitCard;
    private int debitCardCvv;

    public PaymentDetails(int id, String name, double balance, String accountType, String upiId, int digitalWalletId, String ifscCode, long creditCard, int creditCardCvv, long debitCard, int debitCardCvv) {
        this.id = nextId++;
        this.name = name;
        this.balance = balance;
        this.accountType = accountType;
        this.upiId = upiId;
        this.digitalWalletId = digitalWalletId;
        this.ifscCode = ifscCode;
        this.creditCard = creditCard;
        this.creditCardCvv = creditCardCvv;
        this.debitCard = debitCard;
        this.debitCardCvv = debitCardCvv;
    }
    public PaymentDetails() {
        this.id = nextId++;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getUpiId() {
        return upiId;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    public int getDigitalWalletId() {
        return digitalWalletId;
    }

    public void setDigitalWalletId(int digitalWalletId) {
        this.digitalWalletId = digitalWalletId;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public long getCreditCard() {
        return creditCard;
    }

    public void setCreditCard(long creditCard) {
        this.creditCard = creditCard;
    }

    public int getCreditCardCvv() {
        return creditCardCvv;
    }

    public void setCreditCardCvv(int creditCardCvv) {
        this.creditCardCvv = creditCardCvv;
    }

    public long getDebitCard() {
        return debitCard;
    }

    public void setDebitCard(long debitCard) {
        this.debitCard = debitCard;
    }

    public int getDebitCardCvv() {
        return debitCardCvv;
    }

    public void setDebitCardCvv(int debitCardCvv) {
        this.debitCardCvv = debitCardCvv;
    }

    public void printAll() {
        System.out.println("\n========== Account Information ==========");
        System.out.println("Account ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
        System.out.println("\n========== Payment Details ==========");
        System.out.println("UPI ID: " + upiId);
        System.out.println("Digital Wallet ID: " + digitalWalletId);
        System.out.println("IFSC Code: " + ifscCode);
        System.out.println("Credit Card: " + creditCard);
        System.out.println("Credit Card CVV: " + creditCardCvv);
        System.out.println("Debit Card: " + debitCard);
        System.out.println("Debit Card CVV: " + debitCardCvv);
        System.out.println("=========================================\n");
    }


}
