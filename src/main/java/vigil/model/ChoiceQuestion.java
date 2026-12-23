package vigil.model;

import java.util.List;
import java.util.Random;

/** Owner: member 1. */
public abstract class ChoiceQuestion extends Question {

    protected ChoiceQuestion(String id, String courseId, String text, String topic, Difficulty difficulty, int marks, List<String> options, int correctOption) {
        super(id, courseId, text, topic, difficulty, marks);
    }

    public List<String> getOptions() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    public int getCorrectOption() {
        throw new UnsupportedOperationException("TODO member 1");
    }

    /** Option numbers in a random order. The question itself does not change. */
    public List<Integer> shuffledOptionOrder(Random random) {
        throw new UnsupportedOperationException("TODO member 1");
    }
}
