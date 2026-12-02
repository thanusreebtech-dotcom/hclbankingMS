package account;

import exception.InsufficientBalance;

public class CurrentAccount extends Account {
    private double overdraftLimit;
    CurrentAccount(){

    }
    CurrentAccount(int accountNumber,String accountHolder, double balance,double overdraftLimit){
        super(accountNumber,accountHolder,balance);
        this.overdraftLimit = overdraftLimit;
    }

public void withdraw(int amt) throws InsufficientBalance{
    if(this.balance - amt >= overdraftLimit){
        this.balance =- amt;
    }else{
        throw new InsufficientBalance("Insufficient balance");
   // System.out.println("insufficient bal");
}


}
}