package editor.format;

public class UnderlineDecorator implements TextDecorator {
    @Override
    public String style() { return "-fx-underline: true;"; }
}