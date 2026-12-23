package vigil.ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;

/** Owner: member 1. */
public class QuestionBankScreen implements Screen {

    @Override
    public String getTitle() {
        return "Question bank";
    }

    @Override
    public Parent getView() {
        return new Label("Question bank: to be built by member 1");
    }
}
