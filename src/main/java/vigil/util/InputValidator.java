package vigil.util;

import vigil.exception.InvalidInputException;

/** Owner: member 1. */
public final class InputValidator {

    private InputValidator() { }

    public static String requireText(String fieldName, String value) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public static String requireEmail(String value) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public static int requirePositiveInt(String fieldName, String value) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
