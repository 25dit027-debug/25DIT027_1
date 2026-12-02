package club.model;

public class FreezeLimitException extends Exception {
    private static final long serialVersionUID = 1L;

    public FreezeLimitException(String message) {
        super(message);
    }
}
