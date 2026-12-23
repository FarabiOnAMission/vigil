package vigil.exception;

/** The bank cannot satisfy a paper rule. */
public class InsufficientQuestionsException extends Exception {
    public InsufficientQuestionsException(String message) {
        super(message);
    }
}
