package vigil.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

/** Owner: member 1. Opens the main window. Every screen is already listed, so members 2 and 3 never edit this file. */
public class MainApp extends Application {

    private static final Screen[] SCREENS = {
        new LoginScreen(), new AdminScreen(), new QuestionBankScreen(), new PaperBuilderScreen(), new ExamScreen(),
        new MonitoringDashboard(), new GradingScreen(), new ResultsScreen(), new AnalyticsScreen()
    };

    @Override
    public void start(Stage stage) {
        TabPane tabs = new TabPane();
        for (Screen screen : SCREENS) {
            Tab tab = new Tab(screen.getTitle(), screen.getView());
            tab.setClosable(false);
            tabs.getTabs().add(tab);
        }
        stage.setTitle("Vigil");
        stage.setScene(new Scene(tabs, 960, 600));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
