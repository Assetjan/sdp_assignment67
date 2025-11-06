package editor;

import editor.di.AppContainer;
import editor.ui.MainView;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        AppContainer c = new AppContainer();
        new MainView(stage, c).show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}