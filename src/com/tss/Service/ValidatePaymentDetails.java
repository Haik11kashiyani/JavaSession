package com.tss.Service;

import com.tss.entitys.BankAccount;

public class ValidatePaymentDetails  {


    public boolean upiValidation(String upiId)
    {
            return false;
    }
    public boolean netBankingValidation(String ifscCode,int accountNumber)
    {
        return true;
    }
    public boolean creditCardValidation(int creditcardnumber,int cvvnumber)
    {
        return true;
    }
    public boolean debitCardValidation(int debitcvvnumber,int debitCardValidation)
    {
        return true;
    }
    public boolean digitalWalletValidation(int walletId)
    {
        return true;
    }
}
