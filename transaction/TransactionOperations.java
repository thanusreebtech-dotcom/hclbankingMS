package transaction;
import exception.*;
public interface TransactionOperations {

    void deposit(double amt) throws InvalidAccount;
    void withdraw(double amt) throws InsufficientBalance;
   
} 
