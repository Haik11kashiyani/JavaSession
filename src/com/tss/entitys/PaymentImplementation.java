package com.tss.entitys;
import com.tss.Service.ValidatePaymentDetails;
import static com.tss.Validation.ValidationForAll.*;

public class PaymentImplementation implements PaymentSystem {
    ValidatePaymentDetails validatePaymentDetails= new ValidatePaymentDetails();

    @Override
    public void upiPayment() {

        System.out.println("enter the upi id:");
        String upiId=inputString();
        boolean b = validatePaymentDetails.upiValidation(upiId);
        if (b)
            System.out.println("invalid upi id..");
        else
            System.out.println("transaction done");

    }

    @Override
    public void creditCardPayment() {
        System.out.println("enter the credit card number ");
        int creditcardnumber=inputInteger();
        System.out.println("enter the C.V.V number ");
        int cvvnumber=inputInteger();

        boolean b = validatePaymentDetails.creditCardValidation(cvvnumber,creditcardnumber);
        if (b)
            System.out.println("invalid credit card or cvv..");
        else
            System.out.println("transaction done");

    }

    @Override
    public void debitCardPayment() {
        System.out.println("enter the debit card number ");
        int debitcardnumber=inputInteger();
        System.out.println("enter the C.V.V number ");
        int debitcvvnumber=inputInteger();

        boolean b = validatePaymentDetails.debitCardValidation(debitcvvnumber,debitcardnumber);
        if (b)
            System.out.println("invalid debit card or cvv..");
        else
            System.out.println("transaction done");

    }

    @Override
    public void netBankingPayment() {
        System.out.println("enter the account number:");
        int accountNumber=inputInteger();
        System.out.println("enter the ifsc code:");
        String  ifscCode=inputString();
        boolean b = validatePaymentDetails.netBankingValidation(ifscCode,accountNumber);
        if (b)
            System.out.println("invalid ifsc code or account number");
        else
            System.out.println("transaction done");

    }

    @Override
    public void walletPayment() {
        System.out.println("enter the wallet id:");
        int walletId=inputInteger();
        boolean b = validatePaymentDetails.digitalWalletValidation(walletId);
        if (b)
            System.out.println("invalid wallet id..");
        else
            System.out.println("transaction done");

    }
}
