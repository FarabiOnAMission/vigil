package vigil.service;

import vigil.exception.InsufficientQuestionsException;
import vigil.model.Exam;
import vigil.model.ExamPaper;
import vigil.model.Question;
import java.util.List;

/** Agreed by all, owner: member 2. Strategy pattern. The same seed must always give the same papers. */
public interface PaperStrategy {
    List<ExamPaper> build(Exam exam, List<Question> bank, long seed) throws InsufficientQuestionsException;
}
