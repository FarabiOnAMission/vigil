package vigil.exception;

/** The exam is not open now, or not for this student. */
public class ExamNotAvailableException extends Exception {
    public ExamNotAvailableException(String message) {
        super(message);
    }
}
