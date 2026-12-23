package vigil.model;

import vigil.exception.InvalidInputException;
import java.util.List;

/** Owner: member 1. */
public class Course implements FileStorable, Searchable {

    public Course(String id, String name, String teacherId, List<String> studentIds) {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getId() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getName() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getTeacherId() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public List<String> getStudentIds() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public static Course fromFileLine(String line) throws InvalidInputException {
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
