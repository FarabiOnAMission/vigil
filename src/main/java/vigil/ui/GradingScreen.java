package vigil.ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;

/** Owner: member 2. */
public class GradingScreen implements Screen {

    @Override
    public String getTitle() {
        return "Grading";
    }

    @Override
    public Parent getView() {
        return new Label("Grading: to be built by member 2");
    }
}
