package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;
import utility.theme.ThemeManager;
import javax.swing.*;

public final class CloseButton extends ColoredButton {

    public CloseButton() {
        super();
        setButtonIcon(new ImageIcon(getClass().getResource("/assets/button-icons/" + ThemeManager.THEME + "-close-btn.png")));
        applyTheme();
    }

    public void applyTheme() {
        setButtonColors(
            ButtonColors.TRANSPARENT,
            ButtonColors.RED_HOVER,
            ButtonColors.RED_FG
        );
        repaint();
    }

}
