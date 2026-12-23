package vigil.storage;

import vigil.exception.InvalidInputException;
import vigil.model.Question;
import vigil.model.QuestionType;

/** Owner: member 1. Factory pattern. */
public final class QuestionFactory {

    private QuestionFactory() { }

    public static Question create(QuestionType type, String... fields) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public static Question fromFileLine(String line) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
