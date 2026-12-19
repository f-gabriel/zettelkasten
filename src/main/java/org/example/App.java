package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        stage.setScene(new Scene(new Label("Zettelkasten"), 400, 300));
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
