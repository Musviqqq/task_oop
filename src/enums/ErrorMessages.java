package enums;
//Task 12-------
public enum ErrorMessages {
    INVALID_PIN("The entered PIN is invalid."),
    INSUFFICIENT_BALANCE("Your account balance is insufficient."),
    DAILY_LIMIT_EXCEEDED("You have exceeded your daily withdrawal limit.");

    private final String message;

    ErrorMessages(String message) {
        this.message = message;
    }
    public String getMessage() {
        return message;
    }
}
