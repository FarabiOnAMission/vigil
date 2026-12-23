package vigil.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AnswerTest {

    @Test
    void keepsTheQuestionIdAndResponse() {
        Answer answer = new Answer("Q-7", "2");

        assertEquals("Q-7", answer.getQuestionId());
        assertEquals("2", answer.getResponse());
    }
}
