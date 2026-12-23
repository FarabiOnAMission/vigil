package vigil.service;

import vigil.exception.InvalidInputException;
import vigil.model.Attempt;
import vigil.model.ExamPaper;
import vigil.model.Question;
import vigil.model.Result;
import java.io.IOException;

/** Owner: member 2. Runs only in a teacher's window, so students' windows never write results.txt. */
public class GradingService {

    public Result autoGrade(ExamPaper paper, Attempt attempt) throws IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void setManualMarks(Result result, Question question, double marks) throws InvalidInputException, IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }
}
