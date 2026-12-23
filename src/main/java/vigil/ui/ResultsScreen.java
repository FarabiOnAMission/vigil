package vigil.ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;

/** Owner: member 2. */
public class ResultsScreen implements Screen {

    @Override
    public String getTitle() {
        return "Results";
    }

    @Override
    public Parent getView() {
        return new Label("Results: to be built by member 2");
    }
}
