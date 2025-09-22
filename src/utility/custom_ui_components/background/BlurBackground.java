package utility.custom_ui_components.background;

import javax.swing.*;
import java.awt.*;

public class BlurBackground extends JPanel {

    private final Image backgroundImage;

    public BlurBackground() {
        ImageIcon icon = new ImageIcon(getClass().getResource("/assets/background/blur.png"));
        Image image = icon.getImage();
        this.backgroundImage = image;
        setLayout(new BorderLayout());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
