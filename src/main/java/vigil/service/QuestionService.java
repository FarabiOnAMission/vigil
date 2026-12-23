package vigil.service;

import vigil.exception.InvalidInputException;
import vigil.exception.ItemNotFoundException;
import vigil.exception.UnauthorizedActionException;
import vigil.model.Difficulty;
import vigil.model.Question;
import vigil.model.QuestionBank;
import java.io.IOException;
import java.util.List;

/** Owner: member 1. */
public class QuestionService {

    public void save(Question question) throws UnauthorizedActionException, InvalidInputException, IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public void delete(String questionId) throws UnauthorizedActionException, ItemNotFoundException, IOException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public QuestionBank bankOf(String courseId) throws ItemNotFoundException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public List<Question> search(String keyword) {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public List<Question> search(String keyword, Difficulty level) {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
