package com.model;

import java.io.Serializable;

public class Account implements Serializable {

    private long accountNumber;  
    private String holderName;
    private String bankName;
    private double balance;

    public Account() {}

    public Account(long accountNumber, String holderName, String bankName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.bankName = bankName;
        this.balance = balance;
    }

    public long getAccountNumber() { return accountNumber; }

    public void setAccountNumber(long accountNumber) { this.accountNumber = accountNumber; }

    public String getHolderName() { return holderName; }

    public void setHolderName(String holderName) { this.holderName = holderName; }

    public String getBankName() { return bankName; }

    public void setBankName(String bankName) { this.bankName = bankName; }

    public double getBalance() { return balance; }

    public void setBalance(double balance) { this.balance = balance; }

    @Override
    public String toString() {
        return "Account [accountNumber=" + accountNumber + ", holderName=" + holderName + ", bankName=" + bankName
                + ", balance=" + balance + "]";
    }
}
