package transaction;

import java.time.LocalDateTime;

public class Transaction {
    private int transactionId;   
     private int accountNumber;   
      private String transactionType;   
     private double amount;
         private LocalDateTime transactionDate;

         Transaction(){

         }
         Transaction(  int transactionId,int accountNumber, String transactionType,  double amount,LocalDateTime transactionDate){
            this.transactionId =transactionId;
            this.accountNumber = accountNumber;
            this.transactionType=transactionType;
            this.amount = amount;
            this.transactionDate = transactionDate;
         }
        public int getTransactionId(){
            return this.transactionId;
        }
        public int getAccountNumber(){
            return this.accountNumber;
        }
        
}
