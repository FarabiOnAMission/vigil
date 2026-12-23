package vigil.model;

/** Owner: member 3. For a choice question the response is the original option number, not the shuffled one. */

/*
    Answer remembers one student's answer to one question.
    It's like one filled-in row on an answer sheet: "Question 7: option 2".
*/
public class Answer {

    private final String  questionId;
    private final String response;


    public Answer(String questionId, String response) {
        this.questionId = questionId;
        this.response = response;
    }

    public String getQuestionId() {
        return questionId;
    }

    public String getResponse() {
        return response;
    }
}
