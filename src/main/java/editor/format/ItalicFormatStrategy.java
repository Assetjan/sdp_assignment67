package editor.format;

import org.fxmisc.richtext.InlineCssTextArea;

public class ItalicFormatStrategy implements TextFormatStrategy {
    private final TextDecorator d = new ItalicDecorator();
    @Override
    public void apply(InlineCssTextArea area, int start, int end) {
        boolean allItalic = true;
        for (int i = start; i < end; i++) {
            String s = area.getStyleOfChar(i);
            if (s == null) s = "";
            if (!s.contains("-fx-font-style:")) allItalic = false;
            else if (!s.replace(" ", "").contains("-fx-font-style:italic;")) allItalic = false;
        }
        for (int i = start; i < end; i++) {
            String base = area.getStyleOfChar(i);
            if (base == null) base = "";
            base = base.replaceAll("-fx-font-style:\s*[^;]+;", "");
            if (!allItalic) base = base + d.style();
            area.setStyle(i, i + 1, base);
        }
    }
    @Override
    public String name() { return "italic"; }
}