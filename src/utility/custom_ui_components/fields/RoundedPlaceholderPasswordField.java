package utility.custom_ui_components.fields;

import utility.theme.colors.FieldColors;
import utility.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class RoundedPlaceholderPasswordField extends JPasswordField implements FocusListener, MouseListener {

    private String placeholder = "";
    private boolean showingPlaceholder = true;
    private Icon leftIcon;
    private int cornerRadius = 18;
    private boolean hovered = false;

    public RoundedPlaceholderPasswordField() {
        initialize();
    }

    public RoundedPlaceholderPasswordField(String placeholder, String iconPath) {
        this.placeholder = placeholder;
        setIconFromPath(iconPath);
        initialize();
    }

    public void setIconFromPath(String iconPath) {
        if (iconPath != null && !iconPath.isEmpty()) {
            String finalPath = "/assets/label-icons/" + ThemeManager.THEME + "-" + iconPath + "-logo.png";
            this.leftIcon = new ImageIcon(getClass().getResource(finalPath));
        }
    }

    private void initialize() {
        setOpaque(false);
        setFont(new Font("SansSerif", Font.PLAIN, 16));
        setBorder(BorderFactory.createEmptyBorder(6, leftIcon != null ? 40 : 10, 6, 10));

        addFocusListener(this);
        addMouseListener(this);

        setEchoChar((char) 0);
        setText(placeholder);
        setForeground(FieldColors.LIGHT_FG_COLOR);
        applyColors();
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
        if (showingPlaceholder) {
            setText("");
            setEchoChar('•');
            setForeground(FieldColors.DEFAULT_FG_COLOR);
            showingPlaceholder = false;
        }
    }

    @Override
    public void focusLost(FocusEvent e) {
        if (getPassword().length == 0) {
            setText(placeholder);
            setEchoChar((char) 0);
            setForeground(FieldColors.LIGHT_FG_COLOR);
            showingPlaceholder = true;
        }
    }

    public void resetPlaceholder() {
        setText(placeholder);
        setEchoChar((char) 0);
        setForeground(FieldColors.LIGHT_FG_COLOR);
        showingPlaceholder = true;
    }

    public void applyTheme() {
        applyColors();
        if (showingPlaceholder) {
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
        if (showingPlaceholder) {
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
