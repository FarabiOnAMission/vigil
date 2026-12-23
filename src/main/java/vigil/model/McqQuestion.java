package vigil.model;

import java.util.List;

/** Owner: member 1. */
public class McqQuestion extends ChoiceQuestion {

    public McqQuestion(String id, String courseId, String text, String topic, Difficulty difficulty, int marks, List<String> options, int correctOption) {
        super(id, courseId, text, topic, difficulty, marks, options, correctOption);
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
