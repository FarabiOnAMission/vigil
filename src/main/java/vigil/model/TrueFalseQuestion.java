package vigil.model;

import java.util.List;

/** Owner: member 1. */
public class TrueFalseQuestion extends ChoiceQuestion {

    public TrueFalseQuestion(String id, String courseId, String text, String topic, Difficulty difficulty, int marks, boolean correct) {
        super(id, courseId, text, topic, difficulty, marks, List.of("True", "False"), correct ? 0 : 1);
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
