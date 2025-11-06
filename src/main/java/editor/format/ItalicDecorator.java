package editor.format;

public class ItalicDecorator implements TextDecorator {
    @Override
    public String style() { return "-fx-font-style: italic;"; }
}