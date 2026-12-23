package vigil.model;

import vigil.exception.InvalidInputException;

/** Owner: member 1. */
public abstract class User implements FileStorable {

    protected User(String id, String name, String email, String passwordHash) {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getId() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getName() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getEmail() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getPasswordHash() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public abstract String getDashboard();

    public static User fromFileLine(String line) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
