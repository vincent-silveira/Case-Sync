package utility.custom_ui_components.labels;

import utility.theme.colors.LabelColors;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

public final class WrappingTextArea extends JLabel {

    private String text = "";
    private Font font = new Font("SansSerif", Font.BOLD, 14);
    private Color textColor;

    private int horizontalPadding = 8;
    private int verticalPadding = 4;

    public WrappingTextArea() {
        updateThemeColors();
        setOpaque(false);
    }

    public WrappingTextArea(String text) {
        this();
        setTextContent(text);
    }

    private void updateThemeColors() {
        textColor = LabelColors.SECONDARY_LABEL_COLOR;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (text == null || text.isEmpty()) {
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setFont(font);
        g2.setColor(textColor);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        FontMetrics fm = g2.getFontMetrics();
        int availableWidth = getWidth() - (2 * horizontalPadding);

        List<String> lines = wrapText(fm, availableWidth);

        int lineHeight = fm.getHeight();
        int textY = verticalPadding + fm.getAscent();

        for (String lineText : lines) {
            g2.drawString(lineText, horizontalPadding, textY);
            textY += lineHeight;
        }

        g2.dispose();
    }

    private List<String> wrapText(FontMetrics fm, int availableWidth) {
        List<String> lines = new ArrayList<>();
        if (text == null || text.isEmpty()) {
            return lines;
        }

        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();

        for (String word : words) {
            String testLine = line.length() > 0 ? line + " " + word : word;
            if (fm.stringWidth(testLine) > availableWidth) {
                lines.add(line.toString());
                line = new StringBuilder(word);
            } else {
                if (line.length() > 0) {
                    line.append(" ");
                }
                line.append(word);
            }
        }

        lines.add(line.toString());
        return lines;
    }

    @Override
    public Dimension getPreferredSize() {
        if (text == null || text.isEmpty()) {
            return new Dimension(400, 30);
        }

        int fixedWidth = 400;
        BufferedImage dummy = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = dummy.createGraphics();
        g2.setFont(font);
        FontMetrics fm = g2.getFontMetrics();

        List<String> lines = wrapText(fm, fixedWidth - (2 * horizontalPadding));
        int totalHeight = lines.size() * fm.getHeight() + (2 * verticalPadding);

        g2.dispose();
        return new Dimension(fixedWidth, totalHeight);
    }

    public void setTextContent(String text) {
        this.text = text;
        repaint();
    }

    public void setFontSize(int size) {
        font = new Font(font.getName(), font.getStyle(), size);
        repaint();
    }

    public void setFontStyle(int style) {
        font = new Font(font.getName(), style, font.getSize());
        repaint();
    }

    public void setFontFamily(String family) {
        font = new Font(family, font.getStyle(), font.getSize());
        repaint();
    }

    public void setFontColor(Color color) {
        this.textColor = color;
        repaint();
    }

    public void refreshTheme() {
        updateThemeColors();
        repaint();
    }
}
