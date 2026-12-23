package vigil.ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;

/** Owner: member 1. */
public class AdminScreen implements Screen {

    @Override
    public String getTitle() {
        return "Admin panel";
    }

    @Override
    public Parent getView() {
        return new Label("Admin panel: to be built by member 1");
    }
}
