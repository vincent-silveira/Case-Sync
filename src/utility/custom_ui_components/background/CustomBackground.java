package utility.custom_ui_components.background;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import utility.theme.ThemeManager;

public class CustomBackground extends JPanel {

    private final int cornerRadius = 20;
    private Color customBg = null;
    private Color customBorder = null;

    public CustomBackground() {
        setOpaque(false);
        setLayout(new BorderLayout());
    }

    public void setCustomBackground(Color bg, Color border) {
        this.customBg = bg;
        this.customBorder = border;
        repaint();
    }

    public void resetToThemeBackground() {
        this.customBg = null;
        this.customBorder = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        int width = getWidth();
        int height = getHeight();

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color background = (customBg != null) ? customBg : ThemeManager.SMALL_COMPONENTS_BG;
        Color border = (customBorder != null) ? customBorder : ThemeManager.SMALL_COMPONENTS_BG_BORDER;

        Shape panelShape = new RoundRectangle2D.Double(
            0, 0, width - 1, height - 1,
            cornerRadius, cornerRadius
        );

        g2.setColor(background);
        g2.fill(panelShape);

        g2.setStroke(new BasicStroke(1.2f));
        g2.setColor(border);
        g2.draw(panelShape);

        g2.dispose();
        super.paintComponent(g);
    }
}
