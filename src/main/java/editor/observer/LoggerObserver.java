package editor.observer;

public class LoggerObserver implements EditorObserver {
    @Override
    public void onEvent(EditorEvent event) {
        System.out.println("[editor] " + event.type() + " " + event.message());
    }
}