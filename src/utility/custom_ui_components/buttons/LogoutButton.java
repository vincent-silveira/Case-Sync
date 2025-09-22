package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

public final class LogoutButton extends ColoredButton {

    public LogoutButton() {
        super("Logout");
        applyTheme();
        setButtonIcon(new ImageIcon(getClass().getResource("/assets/button-icons/logout-logo.png")));
        setHorizontalAlignment(LEFT);
        setBorder(new EmptyBorder(14, 12, 14, 26));
        setIconTextGap(15);
    }

    public void applyTheme() {
        setButtonColors(
            ButtonColors.RED_BG,
            ButtonColors.RED_HOVER,
            ButtonColors.RED_FG
        );
        repaint();
    }
}
