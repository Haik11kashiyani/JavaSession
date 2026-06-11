package com.tss.entitys;

public interface BankAccount {

    void deposit(double amount);
    boolean withdraw(double amount);

    String getName();
    void setName(String name);

    double getBalance();
    void setBalance(double balance);

    String getAccountType();
    void setAccountType(String accountType);

    String getUpiId();
    void setUpiId(String upiId);

    int getDigitalWalletId();
    void setDigitalWalletId(int digitalWalletId);

    String getIfscCode();
    void setIfscCode(String ifscCode);

    long getCreditCard();
    void setCreditCard(long creditCard);

    int getCreditCardCvv();
    void setCreditCardCvv(int creditCardCvv);

    long getDebitCard();
    void setDebitCard(long debitCard);

    int getDebitCardCvv();
    void setDebitCardCvv(int debitCardCvv);

    void printAll();

}
