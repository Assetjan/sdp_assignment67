package editor.format;

import org.fxmisc.richtext.InlineCssTextArea;

public class UnderlineFormatStrategy implements TextFormatStrategy {
    private final TextDecorator d = new UnderlineDecorator();
    @Override
    public void apply(InlineCssTextArea area, int start, int end) {
        boolean allUnder = true;
        for (int i = start; i < end; i++) {
            String s = area.getStyleOfChar(i);
            if (s == null) s = "";
            if (!s.contains("-fx-underline:")) allUnder = false;
            else if (!s.replace(" ", "").contains("-fx-underline:true;")) allUnder = false;
        }
        for (int i = start; i < end; i++) {
            String base = area.getStyleOfChar(i);
            if (base == null) base = "";
            base = base.replaceAll("-fx-underline:\s*[^;]+;", "");
            if (!allUnder) base = base + d.style();
            area.setStyle(i, i + 1, base);
        }
    }
    @Override
    public String name() { return "underline"; }
}