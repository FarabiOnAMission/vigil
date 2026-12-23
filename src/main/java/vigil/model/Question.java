package vigil.model;

/** Owner: member 1. */
public abstract class Question implements FileStorable, Searchable, Gradable {

    protected Question(String id, String courseId, String text, String topic, Difficulty difficulty, int marks) {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getId() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getCourseId() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getText() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public String getTopic() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public Difficulty getDifficulty() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public int getMarks() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    /** Marks earned for this answer. Always 0 when isAutoGradable() is false. */

    public abstract double evaluate(Answer answer);

    public abstract boolean isAutoGradable();

    @Override
    public double grade(Answer answer) {
        throw new UnsupportedOperationException("TODO member 1");
    }

    @Override
    public boolean matches(String keyword) {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
