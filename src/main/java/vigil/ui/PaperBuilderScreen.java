package vigil.ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;

/** Owner: member 2. */
public class PaperBuilderScreen implements Screen {

    @Override
    public String getTitle() {
        return "Paper builder";
    }

    @Override
    public Parent getView() {
        return new Label("Paper builder: to be built by member 2");
    }
}
