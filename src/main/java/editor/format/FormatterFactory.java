package editor.format;

public class FormatterFactory {
    public static TextFormatStrategy create(String id) {
        switch (id.toLowerCase()) {
            case "bold": return new BoldFormatStrategy();
            case "italic": return new ItalicFormatStrategy();
            case "underline": return new UnderlineFormatStrategy();
            default: return new ItalicFormatStrategy();
        }
    }
}