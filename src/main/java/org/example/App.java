package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.controller.Controller;
import org.example.model.Model;
import org.example.view.View;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Model model = new Model();
        View view = new View();
        Controller controller = new Controller(model, view);


        stage.setScene(new Scene(view.getRoot(), 400, 300));
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
