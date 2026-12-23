package vigil.model;

import vigil.exception.InvalidInputException;
import java.util.List;

/** Owner: member 2. One student's paper, in the order that student sees it. */
public class ExamPaper {

    public ExamPaper(String examId, String studentId, List<Question> questions) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public String getExamId() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public String getStudentId() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public List<Question> getQuestions() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public int getTotalMarks() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    /** The order this student sees the options in. The original order until setOptionOrder() is called. */
    public List<Integer> getOptionOrder(String questionId) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void setOptionOrder(String questionId, List<Integer> order) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public List<String> toFileLines() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public static ExamPaper fromFileLines(String examId, String studentId, List<String> lines, List<Question> bank)
            throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 2");
    }
}
