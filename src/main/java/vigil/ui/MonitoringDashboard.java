package vigil.ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;

/** Owner: member 3. */
public class MonitoringDashboard implements Screen {

    @Override
    public String getTitle() {
        return "Monitoring";
    }

    @Override
    public Parent getView() {
        return new Label("Monitoring: to be built by member 3");
    }
}
