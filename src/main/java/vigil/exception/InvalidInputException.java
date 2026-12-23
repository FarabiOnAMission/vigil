package vigil.exception;

/** A field is empty, badly formatted or out of range. */
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) {
        super(message);
    }
}
