package editor.observer;

public class EditorEvent {
    public enum Type { CHANGED, FORMATTED, SAVED }
    private final Type type;
    private final String message;
    private final String payload;

    private EditorEvent(Type type, String message, String payload) {
        this.type = type;
        this.message = message;
        this.payload = payload;
    }

    public static EditorEvent changed(String content) {
        return new EditorEvent(Type.CHANGED, "changed", content);
    }

    public static EditorEvent formatted(String strategy, int start, int end) {
        return new EditorEvent(Type.FORMATTED, "formatted:" + strategy + ":" + start + ":" + end, "");
    }

    public static EditorEvent saved(String path) {
        return new EditorEvent(Type.SAVED, "saved:" + path, "");
    }

    public Type type() { return type; }
    public String message() { return message; }
    public String payload() { return payload; }
}