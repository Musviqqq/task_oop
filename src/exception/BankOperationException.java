package exception;
//Task 12-----
public class BankOperationException extends RuntimeException {
    public final String code;
    public BankOperationException(String code,String message) {
        super(message);
        this.code = code;
    }
}
