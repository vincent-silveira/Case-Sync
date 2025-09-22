package utility.custom_ui_components.labels;

import utility.theme.colors.LabelColors;

import javax.swing.*;
import java.awt.*;
import utility.theme.ThemeManager;

public final class StatusLabel extends JLabel {

    private String text;

    private static final int FONT_SIZE = 14;
    private static final int ARC = 40;
    private static final Insets PADDING = new Insets(6, 20, 6, 20);
    private static final String COMMON_ICON = "\u25CF";

    public StatusLabel() {
        setFont(new Font("SansSerif", Font.BOLD, FONT_SIZE));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(
            PADDING.top, PADDING.left, PADDING.bottom, PADDING.right
        ));
    }

    public StatusLabel(String status) {
        this();
        setStatus(status);
    }

    public void setStatus(String text) {
        this.text = text;
        setText(COMMON_ICON + " " + text);
        applyStyle();
    }

    private void applyStyle() {
        String status = text != null ? text.trim() : "";
        Color statusColor = getStatusColor(status);

        boolean isDarkMode = ThemeManager.IS_DARK_MODE;

        if (!isDarkMode) {
            setForeground(Color.WHITE);
            setBackground(darkenWithAlpha(statusColor, 0.4f, 180));
        } else {
            setForeground(statusColor);
            setBackground(darkenWithAlpha(statusColor, 0.3f, 180));
        }
    }

    private Color getStatusColor(String status) {
        if (status.equalsIgnoreCase("Active")) {
            return LabelColors.ACTIVE;
        } else if (status.equalsIgnoreCase("On Leave")) {
            return LabelColors.ON_LEAVE;
        } else if (status.equalsIgnoreCase("Retired")) {
            return LabelColors.RETIRED;
        } else if (status.equalsIgnoreCase("Suspended")) {
            return LabelColors.SUSPENDED;
        } else if (status.equalsIgnoreCase("Resigned")) {
            return LabelColors.RESIGNED;
        } else if (status.equalsIgnoreCase("Inactive")) {
            return LabelColors.INACTIVE;
        } else if (status.equalsIgnoreCase("Under Maintenance")) {
            return LabelColors.UNDER_MAINTENANCE;
        } else if (status.equalsIgnoreCase("Resolved")) {
            return LabelColors.RESOLVED;
        } else if (status.equalsIgnoreCase("Registered")) {
            return LabelColors.REGISTERED;
        } else if (status.equalsIgnoreCase("Opened")) {
            return LabelColors.OPENED;
        } else if (status.equalsIgnoreCase("In Progress")) {
            return LabelColors.IN_PROGRESS;
        } else if (status.equalsIgnoreCase("On Hold")) {
            return LabelColors.ON_HOLD;
        } else if (status.equalsIgnoreCase("Closed")) {
            return LabelColors.CLOSED;
        } else if (status.equalsIgnoreCase("Rejected")) {
            return LabelColors.REJECTED;
        } else {
            return LabelColors.DEFAULT;
        }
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

    @Override
    public Dimension getPreferredSize() {
        FontMetrics fm = getFontMetrics(getFont());
        int textWidth = fm.stringWidth(getText());
        int textHeight = fm.getHeight();

        int width = textWidth + PADDING.left + PADDING.right;
        int height = textHeight + PADDING.top + PADDING.bottom;

        return new Dimension(width, height);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), ARC, ARC);

        g2.dispose();
        super.paintComponent(g);
    }

    private Color darkenWithAlpha(Color color, float factor, int alpha) {
        int r = (int) (color.getRed() * (1 - factor));
        int g = (int) (color.getGreen() * (1 - factor));
        int b = (int) (color.getBlue() * (1 - factor));
        return new Color(r, g, b, alpha);
    }
}
