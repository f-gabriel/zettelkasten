package org.example.view;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

public class View {
    private final BorderPane root = new BorderPane();
    private final Label placeholderLabel = new Label("Zettelkasten");

    public View(){
        root.setCenter(placeholderLabel);
    }

    public Parent getRoot(){
        return root;
    }
}
