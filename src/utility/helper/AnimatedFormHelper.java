package utility.helper;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnimatedFormHelper extends JFrame {

    // Static method to handle the fade-in animation
    public static void fadeInFrame(JFrame frame) {
        frame.setOpacity(0f);
        frame.setVisible(true);

        Timer timer = new Timer(4, new ActionListener() {
            private float opacity = 0f;

            @Override
            public void actionPerformed(ActionEvent e) {
                // Increment opacity by 0.05 per tick
                opacity += 0.1f;
                if (opacity >= 1f) {
                    opacity = 1f;
                    ((Timer) e.getSource()).stop();
                }
                frame.setOpacity(opacity);
            }
        });
        timer.start();
    }

    public static void fadeOutAndCloseFrame(JFrame frame) {
        Timer timer = new Timer(4, new ActionListener() {
            private float opacity = 1f;

            @Override
            public void actionPerformed(ActionEvent e) {
                opacity -= 0.1f;
                if (opacity <= 0f) {
                    opacity = 0f;
                    ((Timer) e.getSource()).stop();
                    frame.dispose();
                }
                frame.setOpacity(opacity);
            }
        });
        timer.start();
    }

    // Static method to handle the fade-in animation
    public static void fadeInDialog(JDialog dialog) {
        dialog.setOpacity(0f);
        Timer timer = new Timer(4, new ActionListener() {
            private float opacity = 0f;

            @Override
            public void actionPerformed(ActionEvent e) {
                opacity += 0.1f;
                if (opacity >= 1f) {
                    opacity = 1f;
                    ((Timer) e.getSource()).stop();
                }
                dialog.setOpacity(opacity);
            }
        });
        timer.start();
    }

    public static void fadeOutAndCloseDialog(JDialog dialog) {
        Timer timer = new Timer(30, new ActionListener() { // slower timer
            private float opacity = 1f;

            @Override
            public void actionPerformed(ActionEvent e) {
                opacity -= 0.05f; // smaller decrease
                if (opacity <= 0f) {
                    opacity = 0f;
                    ((Timer) e.getSource()).stop();
                    dialog.dispose();
                }
                dialog.setOpacity(opacity);
            }
        });
        timer.start();
    }

    // Fade in panel
    public static void fadeInPanel(JPanel panel) {

        panel.setVisible(true);
        Timer timer = new Timer(5, new ActionListener() {
            private float opacity = 0f;

            @Override
            public void actionPerformed(ActionEvent e) {
                opacity += 0.1f;
                if (opacity >= 1f) {
                    opacity = 1f;
                    ((Timer) e.getSource()).stop();
                }
                panel.putClientProperty("opacity", opacity);
                panel.repaint();
            }
        });
        panel.putClientProperty("opacity", 0f);
        panel.repaint();
        timer.start();
    }
}
