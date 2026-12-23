package vigil.exception;

/** The user's role does not allow this action. */
public class UnauthorizedActionException extends Exception {
    public UnauthorizedActionException(String message) {
        super(message);
    }
}
