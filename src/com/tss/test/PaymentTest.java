package com.tss.test;

import com.tss.Service.ValidatePaymentDetails;
import com.tss.entitys.PaymentDetails;

import static com.tss.Validation.ValidationForAll.inputInteger;
import static com.tss.Validation.ValidationForAll.inputString;

public class PaymentTest {
    public static void main(String[] args) {
        ValidatePaymentDetails validator = new ValidatePaymentDetails();

        while (true) {
            System.out.println("enter the payment type :");
            System.out.println("1. upi\n2. credit card\n3. debit card\n4. net banking\n5. digital wallet\n6. exit");

            int choice = inputInteger();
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

            switch (choice) {
                case 1: // UPI
                    System.out.println("Enter UPI id:");
                    details.setUpiId(inputString());
                    invalid = validator.upiValidation(details.getUpiId());
                    break;

                case 2: // Credit card
                    System.out.println("Enter credit card number:");
                    details.setCreditCardNumber(inputInteger());
                    System.out.println("Enter CVV:");
                    details.setCvv(inputInteger());
                    invalid = validator.creditCardValidation((int) details.getCreditCardNumber(), details.getCvv());
                    break;

                case 3: // Debit card
                    System.out.println("Enter debit card number:");
                    details.setDebitCardNumber(inputInteger());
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
}
