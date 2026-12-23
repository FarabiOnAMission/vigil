package vigil.service;

import vigil.exception.InsufficientQuestionsException;
import vigil.model.Exam;
import vigil.model.ExamPaper;
import vigil.model.Question;
import java.util.List;

/** Owner: member 2. */
public class BalancedPaperStrategy implements PaperStrategy {

    @Override
    public List<ExamPaper> build(Exam exam, List<Question> bank, long seed) throws InsufficientQuestionsException {
        throw new UnsupportedOperationException("TODO member 2");
    }
}
