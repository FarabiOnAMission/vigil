package vigil.service;

import vigil.exception.ExamNotAvailableException;
import vigil.exception.InvalidInputException;
import vigil.exception.ItemNotFoundException;
import vigil.exception.UnauthorizedActionException;
import vigil.model.Exam;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

/** Owner: member 2. */
public class ExamService {

    public void save(Exam exam) throws UnauthorizedActionException, InvalidInputException, IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public Exam find(String examId) throws ItemNotFoundException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public List<Exam> examsOf(String studentId) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void checkCanStart(Exam exam, String studentId, LocalDateTime now) throws ExamNotAvailableException {
        throw new UnsupportedOperationException("TODO member 2");
    }
}
