package editor.model;

import editor.observer.EditorEvent;
import editor.observer.EditorObserver;
import java.util.ArrayList;
import java.util.List;

public class TextEditor {
    private String content = "";
    private final List<EditorObserver> observers = new ArrayList<>();

    public void setContent(String s) {
        content = s;
        notifyAll(EditorEvent.changed(content));
    }

    public String getContent() {
        return content;
    }

    public void addObserver(EditorObserver o) {
        observers.add(o);
    }

    public void removeObserver(EditorObserver o) {
        observers.remove(o);
    }

    private void notifyAll(EditorEvent ev) {
        for (EditorObserver o : observers) o.onEvent(ev);
    }
}
