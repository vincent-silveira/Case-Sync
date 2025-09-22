package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;

public final class LoginButton extends ColoredButton {

    public LoginButton() {
        super("Login");
        applyTheme();
    }

    public void applyTheme() {
        setButtonColors(
            ButtonColors.BLUE_BG,
            ButtonColors.BLUE_HOVER,
            ButtonColors.BLUE_FG
        );
        repaint();
    }
}
