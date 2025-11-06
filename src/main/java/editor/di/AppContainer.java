package editor.di;

import editor.model.TextEditor;
import editor.observer.LoggerObserver;
import editor.service.FileService;

public class AppContainer {
    private final TextEditor editor;
    private final FileService fileService;

    public AppContainer() {
        this.editor = new TextEditor();
        this.fileService = new FileService();
        this.editor.addObserver(new LoggerObserver());
    }

    public TextEditor editor() { return editor; }
    public FileService fileService() { return fileService; }
}
