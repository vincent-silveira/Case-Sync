package utility.custom_ui_components.fields;

import utility.theme.colors.FieldColors;
import utility.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class RoundedPlaceholderTextField extends JTextField implements FocusListener, MouseListener {

    private String placeholder = "";
    private Icon leftIcon;
    private int cornerRadius = 18;
    private boolean hovered = false;

    public RoundedPlaceholderTextField() {
        initialize();
    }

    public RoundedPlaceholderTextField(String placeholder, String iconPath) {
        this.placeholder = placeholder;
        setIconFromPath(iconPath);
        initialize();
    }

    private void initialize() {
        setOpaque(false);
        setFont(new Font("SansSerif", Font.PLAIN, 16));
        setBorder(BorderFactory.createEmptyBorder(6, leftIcon != null ? 40 : 10, 6, 10));
        setText(placeholder);
        setForeground(FieldColors.LIGHT_FG_COLOR);

        addFocusListener(this);
        addMouseListener(this);

        applyColors();
    }

    private void setIconFromPath(String iconPath) {
        if (iconPath != null && !iconPath.isEmpty()) {
            String finalPath = "/assets/label-icons/" + ThemeManager.THEME + "-" + iconPath + "-logo.png";
            this.leftIcon = new ImageIcon(getClass().getResource(finalPath));
        }
    }

    private void applyColors() {
        setCaretColor(FieldColors.CARET_COLOR);
        setSelectionColor(FieldColors.SELECTION_COLOR);
        setSelectedTextColor(FieldColors.SELECTED_TEXT_COLOR);
    }

    private Color getCurrentBackgroundColor() {
        return hovered ? FieldColors.INPUT_BG_HOVER_COLOR : FieldColors.INPUT_BG_COLOR;
    }

    @Override
    protected void paintComponent(Graphics g) {
        int width = getWidth();
        int height = getHeight();

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Shape roundRect = new RoundRectangle2D.Double(0, 0, width - 1, height - 1, cornerRadius, cornerRadius);
        g2.setColor(getCurrentBackgroundColor());
        g2.fill(roundRect);

        g2.setColor(FieldColors.BORDER_COLOR);
        g2.draw(roundRect);

        if (leftIcon != null) {
            int iconY = (height - leftIcon.getIconHeight()) / 2;
            leftIcon.paintIcon(this, g2, 10, iconY);
        }

        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    public void focusGained(FocusEvent e) {
        if (getText().equals(placeholder)) {
            setText("");
            setForeground(FieldColors.DEFAULT_FG_COLOR);
        }
    }

    @Override
    public void focusLost(FocusEvent e) {
        if (getText().isEmpty()) {
            setText(placeholder);
            setForeground(FieldColors.LIGHT_FG_COLOR);
        }
    }

    public void resetPlaceholder() {
        if (getText().isEmpty()) {
            setText(placeholder);
            setForeground(FieldColors.LIGHT_FG_COLOR);
        }
    }

    public void applyTheme() {
        applyColors();
        if (getText().equals(placeholder)) {
            setForeground(FieldColors.LIGHT_FG_COLOR);
        } else {
            setForeground(FieldColors.DEFAULT_FG_COLOR);
        }
        repaint();
    }

    public void setCornerRadius(int radius) {
        this.cornerRadius = radius;
        repaint();
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
        if (getText().isEmpty() || getText().equals(this.placeholder)) {
            setText(placeholder);
            setForeground(FieldColors.LIGHT_FG_COLOR);
        }
    }

    public void setLeftIcon(Icon icon) {
        this.leftIcon = icon;
        setBorder(BorderFactory.createEmptyBorder(6, icon != null ? 40 : 10, 6, 10));
        repaint();
    }

    public void setLeftIconFromPath(String iconPath) {
        setIconFromPath(iconPath);
        setBorder(BorderFactory.createEmptyBorder(6, leftIcon != null ? 40 : 10, 6, 10));
        repaint();
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        hovered = true;
        repaint();
    }

    @Override
    public void mouseExited(MouseEvent e) {
        hovered = false;
        repaint();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }
}
