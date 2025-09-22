package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;
import utility.theme.ThemeManager;

import javax.swing.*;

public final class ThemeToggleButton extends ColoredButton {

    public ThemeToggleButton() {
        super("");
        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);

        applyTheme();
    }

    public void applyTheme() {

        setButtonColors(
            ButtonColors.TRANSPARENT,
            ButtonColors.SWITCH_HOVER,
            ButtonColors.SWITCH_FG
        );
        if (ThemeManager.IS_DARK_MODE) {
            setButtonIcon(new ImageIcon(getClass().getResource("/assets/button-icons/switch-to-light.png")));
            setText("Switch to light mode");
        } else {
            setButtonIcon(new ImageIcon(getClass().getResource("/assets/button-icons/switch-to-dark.png")));
            setText("Switch to dark mode");
        }
        repaint();
    }
}
