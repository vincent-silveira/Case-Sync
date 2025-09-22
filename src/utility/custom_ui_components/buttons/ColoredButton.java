package utility.custom_ui_components.buttons;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ColoredButton extends JButton {

    private Color bgColor;
    private Color hoverColor;
    private Color textColor;

    private boolean isHovered = false;

    public ColoredButton() {
        this("", null);
    }

    public ColoredButton(String text) {
        this(text, null);
    }

    public ColoredButton(String text, Icon icon) {
        super(text, icon);
        initializeDefaults();
        setupHoverListener();
    }

    private void initializeDefaults() {
        setFont(new Font("SansSerif", Font.BOLD, 16));
        setOpaque(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setHorizontalTextPosition(SwingConstants.RIGHT);

        // Only apply icon gap if icon is set
        if (getIcon() != null) {
            setIconTextGap(8);
        }
    }

    private void setupHoverListener() {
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

    public void setButtonColors(Color bgColor, Color hoverColor, Color textColor) {
        this.bgColor = bgColor;
        this.hoverColor = hoverColor;
        this.textColor = textColor;
        setForeground(textColor);
        repaint();
    }

    public void setButtonText(String text) {
        setText(text);
    }

    public void setBackgroundColor(Color color) {
        this.bgColor = color;
        repaint();
    }

    public Color getBackgroundColor() {
        return bgColor;
    }

    public void setButtonIcon(Icon icon) {
        setIcon(icon);
        // Automatically set icon gap if icon is not null
        if (icon != null) {
            setIconTextGap(8);
            setHorizontalTextPosition(SwingConstants.RIGHT);
        }
    }

    public void setFontStyle(int style, int size) {
        setFont(new Font("SansSerif", style, size));
    }

    public void setFontSize(int size) {
        Font current = getFont();
        setFont(new Font(current.getFamily(), current.getStyle(), size));
    }

    public void setDefaultFont() {
        setFont(new Font("SansSerif", Font.BOLD, 16));
    }

    public void setButtonCursor(Cursor cursor) {
        setCursor(cursor);
    }

    public void setTextPosition(int position) {
        setHorizontalTextPosition(position); // e.g. SwingConstants.LEFT, RIGHT, CENTER
    }

    public void setIconGap(int gap) {
        setIconTextGap(gap);
    }

    public void refresh() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color currentBg = isHovered ? hoverColor : bgColor;
        if (currentBg != null) {
            g2.setColor(currentBg);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
        }

        super.paintComponent(g);
        g2.dispose();
    }

}
