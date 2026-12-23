package vigil.ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;

/** Owner: member 1. */
public class AnalyticsScreen implements Screen {

    @Override
    public String getTitle() {
        return "Analytics";
    }

    @Override
    public Parent getView() {
        return new Label("Analytics: to be built by member 1");
    }
}
