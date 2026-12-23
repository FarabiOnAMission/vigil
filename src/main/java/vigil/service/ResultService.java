package vigil.service;

import vigil.exception.ItemNotFoundException;
import vigil.exception.UnauthorizedActionException;
import vigil.model.Result;
import java.io.IOException;
import java.util.List;

/** Owner: member 2. */
public class ResultService {

    public List<Result> resultsOf(String examId) throws IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void publish(String examId) throws UnauthorizedActionException, IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void saveFeedback(Result result, String feedback) throws IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public Result publishedResult(String examId, String studentId) throws ItemNotFoundException, IOException {
        throw new UnsupportedOperationException("TODO member 2");
    }
}
