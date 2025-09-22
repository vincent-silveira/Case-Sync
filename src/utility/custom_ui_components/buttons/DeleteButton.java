package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;
import javax.swing.ImageIcon;

public final class DeleteButton extends ColoredButton {

    public DeleteButton() {
        super();
        setButtonIcon(new ImageIcon(getClass().getResource("/assets/button-icons/delete-icon.png")));
        applyTheme();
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
