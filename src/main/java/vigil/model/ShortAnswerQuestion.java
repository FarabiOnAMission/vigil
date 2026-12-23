package vigil.model;

/** Owner: member 1. */
public class ShortAnswerQuestion extends Question {

    public ShortAnswerQuestion(String id, String courseId, String text, String topic, Difficulty difficulty, int marks) {
        super(id, courseId, text, topic, difficulty, marks);
    }

    @Override
    public double evaluate(Answer answer) {
        throw new UnsupportedOperationException("TODO member 1");
    }

    @Override
    public boolean isAutoGradable() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    @Override
    public String toFileLine() {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
