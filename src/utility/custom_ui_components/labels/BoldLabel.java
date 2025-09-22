package utility.custom_ui_components.labels;

import utility.theme.colors.LabelColors;
import javax.swing.*;
import java.awt.*;

public class BoldLabel extends JLabel {

    public BoldLabel() {
        this("");
    }

    public BoldLabel(String text) {
        super(text);
        setFont(new Font("SansSerif", Font.BOLD, 15));
        updateThemeColors();
        setOpaque(false);
    }

    private void updateThemeColors() {
        setForeground(LabelColors.SECONDARY_LABEL_COLOR);
    }

    public void setFontColor(Color color) {
        setForeground(color);
        repaint();
    }

    public void setTextContent(String text) {
        setText(text);
        repaint();
    }

    public void setFontSize(int size) {
        setFont(new Font(getFont().getName(), getFont().getStyle(), size));
        repaint();
    }

    public void setFontStyle(int style) {
        setFont(new Font(getFont().getName(), style, getFont().getSize()));
        repaint();
    }

    public void setFontFamily(String family) {
        setFont(new Font(family, getFont().getStyle(), getFont().getSize()));
        repaint();
    }

    public void refreshTheme() {
        updateThemeColors();
        repaint();
    }
}
