package vigil.model;

import vigil.exception.InvalidInputException;
import java.time.LocalDateTime;
import java.util.List;

/** Owner: member 2. */
public class Exam implements FileStorable, Searchable {

    public Exam(String id, String courseId, String title, LocalDateTime start, LocalDateTime end,
                int durationMinutes, List<String> studentIds, PaperMode mode, List<PaperRule> rules) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public String getId() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public String getCourseId() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public String getTitle() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public LocalDateTime getStart() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public LocalDateTime getEnd() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public int getDurationMinutes() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public List<String> getStudentIds() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public PaperMode getMode() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public List<PaperRule> getRules() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void setSchedule(LocalDateTime start, LocalDateTime end) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public void setDuration(int minutes) {
        throw new UnsupportedOperationException("TODO member 2");
    }

    public static Exam fromFileLine(String line) throws InvalidInputException {
        throw new UnsupportedOperationException("TODO member 2");
    }

    @Override
    public String toFileLine() {
        throw new UnsupportedOperationException("TODO member 2");
    }

    @Override
    public boolean matches(String keyword) {
        throw new UnsupportedOperationException("TODO member 2");
    }
}
