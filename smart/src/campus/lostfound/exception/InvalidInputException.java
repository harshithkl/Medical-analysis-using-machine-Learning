package campus.lostfound.exception;

/**
 * Custom checked exception thrown when user input fails validation rules
 * (such as empty text, invalid menu choices, or unsupported status values).
 */
public class InvalidInputException extends Exception {
    private static final long serialVersionUID = 1L;

    public InvalidInputException(String message) {
        super(message);
    }

    public InvalidInputException(String message, Throwable cause) {
        super(message, cause);
    }
}
