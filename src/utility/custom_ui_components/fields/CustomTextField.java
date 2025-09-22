package utility.custom_ui_components.fields;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import utility.theme.colors.FieldColors;

public class CustomTextField extends JTextField {

    private final int cornerRadius = 20;
    private final int borderThickness = 1;
    private final int focusedBorderThickness = 2;

    private boolean isHovered = false;
    private boolean isFocused = false;

    private Color bgColor;
    private Color fgColor;
    private Color caretColor;
    private Color disabledColor;
    private Color selectionBgColor;
    private Color selectionFgColor;
    private Color borderColor;
    private Color focusedBorderColor;
    private Color hoverColor;

    public CustomTextField() {
        applyTheme();
        setupUI();
        setupListeners();
    }

    private void applyTheme() {
        bgColor = FieldColors.INPUT_BG_COLOR;
        fgColor = FieldColors.DEFAULT_FG_COLOR;
        caretColor = FieldColors.CARET_COLOR;
        disabledColor = FieldColors.LIGHT_FG_COLOR;
        selectionBgColor = FieldColors.SELECTION_COLOR;
        selectionFgColor = FieldColors.SELECTED_TEXT_COLOR;
        borderColor = FieldColors.BORDER_COLOR;
        focusedBorderColor = FieldColors.EFFECT_BLUE;
        hoverColor = FieldColors.INPUT_BG_HOVER_COLOR;
    }

    private void setupUI() {
        setOpaque(false);
        setFont(new Font("SansSerif", Font.PLAIN, 16));
        setForeground(fgColor);
        setCaretColor(caretColor);
        setSelectionColor(selectionBgColor);
        setSelectedTextColor(selectionFgColor);
        setBorder(new EmptyBorder(6, 12, 6, 12));
    }

    private void setupListeners() {
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true;
                repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false;
                repaint();
            }
        });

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

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color currentBg = !isEnabled() ? disabledColor : isHovered ? hoverColor : bgColor;
        g2.setColor(currentBg);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);

        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int thickness = isFocused ? focusedBorderThickness : borderThickness;
        Color currentBorderColor = isFocused ? focusedBorderColor : borderColor;

        g2.setColor(currentBorderColor);
        g2.setStroke(new BasicStroke(thickness));
        g2.drawRoundRect(thickness / 2, thickness / 2,
            getWidth() - thickness, getHeight() - thickness,
            cornerRadius, cornerRadius);

        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        setForeground(enabled ? fgColor : disabledColor);
    }
}
