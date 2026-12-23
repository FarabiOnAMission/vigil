package vigil.ui;

import javafx.scene.Parent;
import javafx.scene.control.Label;

/** Owner: member 1. */
public class LoginScreen implements Screen {

    @Override
    public String getTitle() {
        return "Login";
    }

    @Override
    public Parent getView() {
        return new Label("Login: to be built by member 1");
    }
}
