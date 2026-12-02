package account;

import transaction.TransactionOperations;


import exception.*;

public abstract class Account implements TransactionOperations {
     int accountNumber;
     String accountHolder;
     double balance;

    Account(){

    }
    Account(int accountNumber,String accountHolder, double balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    public int getAccountNumber(){
        return this.accountNumber;
    }
    public void setAccountNumber(int accountNumber){
        this.accountNumber = accountNumber;
    }
    public String getAccountHolder(){
        return this.accountHolder;
    }
    public void setAccountHolder(String accountHolder){
        this.accountHolder = accountHolder;
    }
    public double getBalance(){
        return this.balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    public void deposit(double amt) throws InvalidAccount{
        this.balance=this.balance+amt;
    }
    public void withdraw(double amt) throws InsufficientBalance{

    }
   
    public String toString(){
        return "Account Number:"+this.accountNumber+"\nAccountHolder:"+this.accountHolder+
        "Balance:"+this.balance;
    }

}
