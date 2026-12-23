package vigil.model;

import vigil.exception.InvalidInputException;
import java.util.Map;

/** Owner: member 2. Its id is examId + "-" + studentId, so one student has one result per exam. */
public class Result implements FileStorable {

    public Result(String examId, String studentId) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public String getId() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public String getExamId() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public String getStudentId() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public Map<String, Double> getMarksByQuestion() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void setMarks(String questionId, double marks) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public double getTotal() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public String getFeedback() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void setFeedback(String feedback) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public boolean isPublished() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void setPublished(boolean published) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public static Result fromFileLine(String line) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    @Override
    public String toFileLine() {
        throw new UnsupportedOperationException("TODO member 2");
    }
}
