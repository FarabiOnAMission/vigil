package vigil.exception;

/** The attempt is already submitted. */
public class ExamAlreadySubmittedException extends Exception {
    public ExamAlreadySubmittedException(String message) {
        super(message);
    }
}
