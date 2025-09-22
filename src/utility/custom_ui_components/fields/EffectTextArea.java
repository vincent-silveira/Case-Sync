package utility.custom_ui_components.fields;

import utility.theme.colors.FieldColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class EffectTextArea extends JTextArea {

    private final int cornerRadius = 16;
    private final int borderThickness = 1;

    private boolean isHovered = false;

    private Color bgColor;
    private Color fgColor;
    private Color borderColor;
    private Color hoverColor;
    private Color placeholderColor;

    private Color defaultBorderColor;
    private Color defaultFgColor;
    private Color defaultPlaceholderColor;

    private String placeholder = "";
    private Font placeholderFont = new Font("SansSerif", Font.BOLD, 14);

    public EffectTextArea(String placeholder) {
        super();
        this.placeholder = placeholder;
        init();
    }

    public EffectTextArea() {
        this("");
    }

    private void init() {
        setOpaque(false);
        setEditable(false);
        setFocusable(false);
        setLineWrap(true);
        setWrapStyleWord(true);
        setBorder(new EmptyBorder(8, 12, 8, 12));
        setFont(new Font("SansSerif", Font.BOLD, 16));
        setCaretColor(new Color(0, 0, 0, 0)); // hide caret

        applyTheme();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }
        });
    }

    public void applyTheme() {
        bgColor = FieldColors.INPUT_BG_COLOR;
        fgColor = FieldColors.DEFAULT_FG_COLOR;
        borderColor = FieldColors.BORDER_COLOR;
        hoverColor = FieldColors.INPUT_BG_HOVER_COLOR;
        placeholderColor = FieldColors.LIGHT_FG_COLOR;

        defaultBorderColor = borderColor;
        defaultFgColor = fgColor;
        defaultPlaceholderColor = placeholderColor;

        setForeground(fgColor);
        repaint();
    }

    public void setPlaceholder(String text) {
        this.placeholder = text;
        repaint();
    }

    public void setPlaceholderColor(Color color) {
        this.placeholderColor = color;
        repaint();
    }

    public void setPlaceholderFont(Font font) {
        this.placeholderFont = font;
        repaint();
    }

    public void setTextColor(Color color) {
        this.fgColor = color;
        setForeground(color);
        repaint();
    }

    public void setBorderColor(Color color) {
        this.borderColor = color;
        repaint();
    }

    // === Effects ===
    public void setBlueEffect() {
        setBorderColor(FieldColors.EFFECT_BLUE);
        setPlaceholderColor(FieldColors.EFFECT_BLUE);
    }

    public void setGreenEffect() {
        setBorderColor(FieldColors.EFFECT_GREEN);
        setPlaceholderColor(FieldColors.EFFECT_GREEN);
    }

    public void setRedEffect() {
        setBorderColor(FieldColors.EFFECT_RED);
        setPlaceholderColor(FieldColors.EFFECT_RED);
    }

    public void resetEffect() {
        setText("");
        setBorderColor(defaultBorderColor);
        setTextColor(defaultFgColor);
        setPlaceholderColor(defaultPlaceholderColor);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(isHovered ? hoverColor : bgColor);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        g2.dispose();

        super.paintComponent(g);

        if (getText().isEmpty() && !placeholder.isEmpty()) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setFont(placeholderFont);
            g2d.setColor(placeholderColor);
            FontMetrics fm = g2d.getFontMetrics();
            int x = getInsets().left;
            int y = getInsets().top + fm.getAscent();
            g2d.drawString(placeholder, x, y);
            g2d.dispose();
            super.paintComponent(g);
        }
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(borderColor);
        g2.setStroke(new BasicStroke(borderThickness));
        g2.drawRoundRect(borderThickness / 2, borderThickness / 2,
            getWidth() - borderThickness, getHeight() - borderThickness,
            cornerRadius, cornerRadius);
        g2.dispose();
    }
}
