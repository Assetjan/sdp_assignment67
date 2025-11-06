package editor.ui;

import editor.di.AppContainer;
import editor.format.FormatterFactory;
import editor.format.TextFormatStrategy;
import editor.model.TextEditor;
import editor.service.FileService;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.fxmisc.richtext.InlineCssTextArea;

import java.nio.file.Path;

public class MainView {
    private final Stage stage;
    private final AppContainer container;
    private final TextEditor editor;
    private final InlineCssTextArea textArea;
    private Path currentFile;
    private final Label pathLabel = new Label("");

    public MainView(Stage stage, AppContainer container) {
        this.stage = stage;
        this.container = container;
        this.editor = container.editor();
        this.textArea = new InlineCssTextArea();
    }

    public void show() {
        Button bold = new Button("Bold");
        Button italic = new Button("Italic");
        Button underline = new Button("Underline");
        Button open = new Button("Open");
        Button saveAs = new Button("Save As");
        Button undo = new Button("Undo");
        Button redo = new Button("Redo");

        bold.setOnAction(e -> apply(FormatterFactory.create("bold")));
        italic.setOnAction(e -> apply(FormatterFactory.create("italic")));
        underline.setOnAction(e -> apply(FormatterFactory.create("underline")));
        undo.setOnAction(e -> textArea.undo());
        redo.setOnAction(e -> textArea.redo());

        open.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text", "*.txt"));
            var f = fc.showOpenDialog(stage);
            if (f != null) {
                currentFile = f.toPath();
                String content = container.fileService().read(currentFile);
                textArea.replaceText(content);
                editor.setContent(content);
                updateTitle();
            }
        });

        saveAs.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text", "*.txt"));
            var f = fc.showSaveDialog(stage);
            if (f != null) {
                currentFile = f.toPath();
                container.fileService().write(currentFile, textArea.getText());
                editor.setContent(textArea.getText());
                updateTitle();
            }
        });

        HBox bar = new HBox(8, bold, italic, underline, undo, redo, open, saveAs);
        bar.setPadding(new Insets(8));
        pathLabel.setPadding(new Insets(0,8,8,8));
        VBox root = new VBox(bar, pathLabel, textArea);
        VBox.setVgrow(textArea, Priority.ALWAYS);
        textArea.setWrapText(true);

        textArea.textProperty().addListener((obs, o, n) -> editor.setContent(n));

        stage.setTitle("Text Editor");
        stage.setScene(new Scene(root, 760, 520));
        stage.show();
    }

    private void apply(TextFormatStrategy strategy) {
        int s = textArea.getSelection().getStart();
        int e = textArea.getSelection().getEnd();
        if (s == e) return;
        strategy.apply(textArea, s, e);
        editor.setContent(textArea.getText());
    }

    private void updateTitle() {
        String p = currentFile != null ? currentFile.toString() : "";
        pathLabel.setText(p);
        stage.setTitle("Text Editor" + (p.isEmpty() ? "" : " - " + p));
    }
}