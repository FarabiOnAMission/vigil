package vigil.ui;

import javafx.scene.Parent;

/** Agreed by all. MainApp shows any screen without knowing which one it is. */
public interface Screen {
    String getTitle();

    Parent getView();
}
