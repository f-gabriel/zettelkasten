package org.example.view;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.BorderPane;
import org.fxmisc.flowless.VirtualizedScrollPane;
import org.fxmisc.richtext.StyleClassedTextArea;

import java.util.Collections;

public class View {
    private final BorderPane root = new BorderPane();
    private StyleClassedTextArea textArea = new StyleClassedTextArea();
    private final String PLACEHOLDER = "Zettelkasten";

    public View(){
        textArea.setWrapText(true);
        textArea.setEditable(false);

        textArea.append(PLACEHOLDER + "\n", Collections.singleton("heading"));
        textArea.append("This is a standard paragraph that users can select and copy \n", Collections.emptyList());
        textArea.append("this text is bold \n", Collections.singleton("bold-text"));

        ToggleButton editToggle = new ToggleButton("Edit");
        editToggle.setOnAction(e -> textArea.setEditable(editToggle.isSelected()));

        VirtualizedScrollPane<StyleClassedTextArea> scrollPane = new VirtualizedScrollPane<>(textArea);

        root.setTop(editToggle);
        root.setCenter(scrollPane);
    }

    public Parent getRoot(){
        return root;
    }
}
