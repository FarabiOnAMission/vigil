package vigil.model;

/** Owner: member 1. */
public class Student extends User implements Searchable {

    public Student(String id, String name, String email, String passwordHash) {
        super(id, name, email, passwordHash);
    }

    @Override
    public String getDashboard() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    @Override
    public String toFileLine() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    @Override
    public boolean matches(String keyword) {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
