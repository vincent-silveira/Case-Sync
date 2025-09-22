package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;

public final class ClearButton extends ColoredButton {

    public ClearButton() {
        super("Clear");
        applyTheme();
    }

    public void applyTheme() {
        setButtonColors(
            ButtonColors.GREY_BG,
            ButtonColors.GREY_HOVER,
            ButtonColors.GREY_FG
        );
        repaint();
    }
}
