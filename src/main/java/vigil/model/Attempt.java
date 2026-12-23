package vigil.model;

import vigil.exception.ExamAlreadySubmittedException;
import vigil.exception.InvalidInputException;
import java.util.List;
import java.util.Map;

/** Owner: member 3. */
public class Attempt {

    public Attempt(String examId, String studentId, int remainingSeconds) {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public String getExamId() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public String getStudentId() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public AttemptStatus getStatus() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public int getRemainingSeconds() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public void setRemainingSeconds(int seconds) {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public Map<String, Answer> getAnswers() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public void putAnswer(Answer answer) throws ExamAlreadySubmittedException {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public List<ProctorEvent> getEvents() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public void addEvent(ProctorEvent event) {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public int getSuspicionLevel() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public void markSubmitted() throws ExamAlreadySubmittedException {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public List<String> toFileLines() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public static Attempt fromFileLines(String examId, String studentId, List<String> lines) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 3");
    }
}
