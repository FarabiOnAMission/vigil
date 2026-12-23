package vigil.service;

import vigil.exception.InsufficientQuestionsException;
import vigil.exception.ItemNotFoundException;
import vigil.model.Exam;
import vigil.model.ExamPaper;
import java.io.IOException;
import java.util.List;

/** Owner: member 2. */
public class PaperService {

    public List<ExamPaper> generate(Exam exam) throws InsufficientQuestionsException, ItemNotFoundException, IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public List<ExamPaper> generate(Exam exam, long seed) throws InsufficientQuestionsException, ItemNotFoundException, IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public ExamPaper paperOf(String examId, String studentId) throws ItemNotFoundException, IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }
}
