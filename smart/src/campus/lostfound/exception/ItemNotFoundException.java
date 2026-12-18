package campus.lostfound.exception;

/**
 * Custom checked exception thrown when an item cannot be located
 * by its ID in the lost and found repository.
 */
public class ItemNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;

    public ItemNotFoundException(String message) {
        super(message);
    }
}
