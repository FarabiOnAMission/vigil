package vigil.service;

import vigil.exception.ExamAlreadySubmittedException;
import vigil.exception.ExamNotAvailableException;
import vigil.model.Attempt;
import vigil.model.Exam;
import java.io.IOException;

/** Owner: member 3. */
public class AttemptService {

    public static final int AUTOSAVE_SECONDS = 5;

    /** Starts a new attempt, or returns the saved one after a crash. */
    public Attempt startOrResume(Exam exam, String studentId) throws ExamNotAvailableException, ExamAlreadySubmittedException, IOException {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public void answer(Attempt attempt, String questionId, String response) throws ExamAlreadySubmittedException {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public void autosave(Attempt attempt) throws IOException {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public void submit(Attempt attempt) throws ExamAlreadySubmittedException, IOException {
        throw new UnsupportedOperationException("TODO member 3");
    }
}
