package com.tss.entitys;

public interface PaymentSystem {
    void upiPayment();
    void creditCardPayment();
    void debitCardPayment();
    void netBankingPayment();
    void walletPayment();

}
