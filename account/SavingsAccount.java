package account;

import exception.InsufficientBalance;

public class SavingsAccount extends Account {
    private double minimumBalance;
    private double interestRate;
    SavingsAccount(){

    }
    SavingsAccount(int accountNumber,String accountHolder, double balance,double minimumBalance,double interestRate){
    super(accountNumber,accountHolder,balance);
        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }
    public void withdraw(double amt) throws InsufficientBalance{
        if(super.getBalance()-amt>=this.minimumBalance){
            this.balance=this.getBalance()-amt;
        }
        else{
            System.out.println("In sufficient balance");
        }
    }
    public void deposit(int amt){
        this.balance=this.balance-amt;
    }
     public String toString(){
        return "Account Number:"+this.accountNumber+"\nAccountHolder:"+this.accountHolder+
        "Balance:"+this.balance;
    }
    void calculateInterest(){
        
    }
}
