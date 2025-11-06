package editor.format;

public class BoldDecorator implements TextDecorator {
    @Override
    public String style() { return "-fx-font-weight: bold;"; }
}