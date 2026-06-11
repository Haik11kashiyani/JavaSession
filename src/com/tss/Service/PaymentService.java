package com.tss.Service;

import com.tss.entitys.PaymentImplementation;


public  class PaymentService {
    public void processPayment(int choice){
        PaymentImplementation paymentSystem= new PaymentImplementation();
        switch (choice) {
                case 1:
                    paymentSystem.upiPayment();
                    break;
                case 2:
                    paymentSystem.creditCardPayment();
                    break;
                case 3:
                    paymentSystem.debitCardPayment();
                    break;
                case 4:
                    paymentSystem.netBankingPayment();
                    break;
                default:
                    paymentSystem.walletPayment();
            }

    }

}

