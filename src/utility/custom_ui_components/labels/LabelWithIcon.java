package utility.custom_ui_components.labels;

import utility.theme.colors.LabelColors;

import javax.swing.*;
import java.awt.*;
import utility.theme.ThemeManager;

public class LabelWithIcon extends JLabel {

    public LabelWithIcon() {
        this("", null);
    }

    public LabelWithIcon(String text, String iconName) {
        super();
        initialize(text, iconName);
    }

    private void initialize(String text, String iconName) {
        setFont(new Font("SansSerif", Font.BOLD, 14));
        setHorizontalAlignment(SwingConstants.LEFT);
        setHorizontalTextPosition(SwingConstants.RIGHT);
        setIconTextGap(8);
        setOpaque(false);

        if (iconName != null) {
            setIconFromName(iconName);
        }

        setText(text);
        updateThemeColors();
    }

    public void setTextAndIcon(String text, String iconName) {
        setText(text);
        setIconFromName(iconName);
        repaint();
    }

    public void setIconFromName(String iconName) {
        try {

            ImageIcon icon = new ImageIcon(getClass().getResource("/assets/card-icons/" + ThemeManager.THEME + "-" + iconName + ".png"));

            setIcon(icon);
        } catch (Exception e) {
            System.err.println("LabelWithIcon: Icon not found - " + iconName);
            setIcon(null);
        }
    }

    private void updateThemeColors() {
        setForeground(LabelColors.SECONDARY_LABEL_COLOR);
    }

    public void refreshTheme() {
        updateThemeColors();
        repaint();
    }

    public void setFontSize(int size) {
        setFont(new Font(getFont().getName(), getFont().getStyle(), size));
    }

    public void setFontStyle(int style) {
        setFont(new Font(getFont().getName(), style, getFont().getSize()));
    }

    public void setFontFamily(String family) {
        setFont(new Font(family, getFont().getStyle(), getFont().getSize()));
    }

    public void setFontColor(Color color) {
        setForeground(color);
    }

    public void setTextContent(String text) {
        setText(text);
        repaint();
    }
}
