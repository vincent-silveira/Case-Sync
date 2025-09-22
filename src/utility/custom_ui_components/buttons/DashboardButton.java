package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;
import utility.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;

public class DashboardButton extends ColoredButton {

    Color borderColor;

    public DashboardButton() {
        super();
        initialize(null);
    }

    public DashboardButton(String text, String iconName) {
        super(text);
        initialize(iconName);
        setBorderPainted(true);
    }

    private void initialize(String iconName) {
        if (iconName != null) {
            setIconFromName(iconName);
        }
        applyTheme();
        setFontSize(18);
    }

    public void applyTheme() {
        setButtonColors(
            ButtonColors.DASHBOARD_BG,
            ButtonColors.DASHBOARD_HOVER,
            ButtonColors.DASHBOARD_FG
        );
        borderColor = ButtonColors.DASHBOARD_BORDER;

        repaint();
    }

    public void setIconFromName(String iconName) {
        String theme = ThemeManager.THEME;
        String path = "/assets/dashboard-buttons/" + theme + "-" + iconName + ".png";
        setButtonIcon(new ImageIcon(getClass().getResource(path)));
        setIconTextGap(10);

        setHorizontalTextPosition(SwingConstants.CENTER);
        setVerticalTextPosition(SwingConstants.BOTTOM);

    }

    public void setTextAndIcon(String text, String iconName) {
        setText(text);
        setIconFromName(iconName);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // Paint background + text/icon first

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (borderColor != null) {
            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(1));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
        }

        g2.dispose();
    }

}
