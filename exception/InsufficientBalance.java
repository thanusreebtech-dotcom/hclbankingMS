package exception;

public class InsufficientBalance extends Exception{
    InsufficientBalance(){}
    InsufficientBalance(String msg){
        super(msg);
    }
}
