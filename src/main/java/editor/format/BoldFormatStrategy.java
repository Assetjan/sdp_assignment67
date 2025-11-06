package editor.format;

import org.fxmisc.richtext.InlineCssTextArea;

public class BoldFormatStrategy implements TextFormatStrategy {
    private final TextDecorator d = new BoldDecorator();
    @Override
    public void apply(InlineCssTextArea area, int start, int end) {
        boolean allBold = true;
        for (int i = start; i < end; i++) {
            String s = area.getStyleOfChar(i);
            if (s == null) s = "";
            if (!s.contains("-fx-font-weight:")) allBold = false;
            else if (!s.replace(" ", "").contains("-fx-font-weight:bold;")) allBold = false;
        }
        for (int i = start; i < end; i++) {
            String base = area.getStyleOfChar(i);
            if (base == null) base = "";
            base = base.replaceAll("-fx-font-weight:\s*[^;]+;", "");
            if (!allBold) base = base + d.style();
            area.setStyle(i, i + 1, base);
        }
    }
    @Override
    public String name() { return "bold"; }
}