package vigil.ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;

/** Owner: member 3. */
public class ExamScreen implements Screen {

    @Override
    public String getTitle() {
        return "Exam";
    }

    @Override
    public Parent getView() {
        return new Label("Exam: to be built by member 3");
    }
}
