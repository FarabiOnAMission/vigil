package vigil.model;

import vigil.exception.InvalidInputException;
import java.time.LocalDateTime;

/** Owner: member 3. */
public abstract class ProctorEvent implements FileStorable {

    protected ProctorEvent(LocalDateTime time, String studentId, String examId) {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public LocalDateTime getTime() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public String getStudentId() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public String getExamId() {
        throw new UnsupportedOperationException("TODO member 3");
    }

    public abstract int getSeverity();

    public static ProctorEvent fromFileLine(String line) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 3");
    }
}
