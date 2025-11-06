package editor.format;

import org.fxmisc.richtext.InlineCssTextArea;

public interface TextFormatStrategy {
    void apply(InlineCssTextArea area, int start, int end);
    String name();
}