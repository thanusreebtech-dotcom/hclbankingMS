package account;

public class SalaryAccount extends Account{
    private double minimumBalance;
    
    SalaryAccount(){

    }
    SalaryAccount(int accountNumber,String accountHolder, double balance,double minimumBalance){
            super(accountNumber,accountHolder,balance);
        this.minimumBalance = minimumBalance;


    }
    public void withdraw(double amt){
        if(this.balance - amt >= this.minimumBalance){
            this.balance =- amt;
        }else{
            System.out.println("insufficient bal");
        }
    }
}
