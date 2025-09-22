package utility.custom_ui_components.image;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import utility.theme.ThemeManager;

public class MakeRoundedProfile implements Icon {

    private final ImageIcon roundedProfileIcon;
    private final int width;
    private final int height;

    public MakeRoundedProfile(String imageName, int cornerRadius, int size) {
        this.width = size;
        this.height = size;

        this.roundedProfileIcon = makeRoundedProfile(imageName, cornerRadius, size);
    }

    private static ImageIcon makeRoundedProfile(String imageName, int cornerRadius, int size) {
        int borderSize = 2;

        if (imageName == null || imageName.trim().isEmpty()) {
            imageName = "user-image.jpg";
        }

        BufferedImage originalImage = loadImage(imageName);

        if (originalImage == null) {
            System.err.println("Failed to load image.");
            return null;
        }

        Color borderColor = ThemeManager.BORDER_COLOR;

        Image scaledImage = originalImage.getScaledInstance(size, size, Image.SCALE_SMOOTH);
        BufferedImage resizedImage = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = resizedImage.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.drawImage(scaledImage, 0, 0, size, size, null);
        g2.dispose();

        BufferedImage mask = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        Graphics2D gMask = mask.createGraphics();
        gMask.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        gMask.setColor(Color.WHITE);
        gMask.fill(new RoundRectangle2D.Float(0, 0, size, size, cornerRadius, cornerRadius));
        gMask.dispose();

        BufferedImage roundedImage = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        applyMask(roundedImage, resizedImage, mask);

        Graphics2D gBorder = roundedImage.createGraphics();
        gBorder.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        float[] dash = {2f, 0f};
        BasicStroke stroke = new BasicStroke(borderSize, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 10f, dash, 0f);
        gBorder.setStroke(stroke);

        gBorder.setColor(borderColor);
        gBorder.draw(new RoundRectangle2D.Float(borderSize / 2f, borderSize / 2f, size - borderSize, size - borderSize, cornerRadius, cornerRadius));
        gBorder.dispose();
        return new ImageIcon(roundedImage);
    }

    private static BufferedImage loadImage(String imageName) {
        BufferedImage originalImage = null;
        try {
            URL imageUrl = MakeRoundedProfile.class.getResource("/assets/pictures/" + imageName);
            if (imageUrl != null) {
                originalImage = ImageIO.read(imageUrl);
            } else {
                imageUrl = MakeRoundedProfile.class.getResource("/assets/default-pictures/user-image.jpg");
                if (imageUrl != null) {
                    originalImage = ImageIO.read(imageUrl);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return originalImage;
    }

    // Apply mask to the image
    private static void applyMask(BufferedImage dest, BufferedImage src, BufferedImage mask) {
        for (int x = 0; x < src.getWidth(); x++) {
            for (int y = 0; y < src.getHeight(); y++) {
                int maskAlpha = (mask.getRGB(x, y) >> 24) & 0xFF;
                int srcPixel = src.getRGB(x, y);

                if (maskAlpha == 0) {
                    dest.setRGB(x, y, 0);
                } else {
                    int alpha = (srcPixel >> 24) & 0xFF;
                    int blendedAlpha = (alpha * maskAlpha) / 255;
                    dest.setRGB(x, y, (blendedAlpha << 24) | (srcPixel & 0xFFFFFF));
                }
            }
        }
    }

    @Override
    public int getIconWidth() {
        return width;
    }

    @Override
    public int getIconHeight() {
        return height;
    }

    @Override
    public void paintIcon(Component c, Graphics g, int x, int y) {
        roundedProfileIcon.paintIcon(c, g, x, y);
    }
}
