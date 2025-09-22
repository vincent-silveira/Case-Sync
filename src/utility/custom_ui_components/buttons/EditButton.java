package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;
import javax.swing.ImageIcon;

public final class EditButton extends ColoredButton {

    public EditButton() {
        super();
        setButtonIcon(new ImageIcon(getClass().getResource("/assets/button-icons/edit-icon-20x20.png")));
        applyTheme();
    }

    public void applyTheme() {
        setButtonColors(
            ButtonColors.GREEN_BG,
            ButtonColors.GREEN_HOVER,
            ButtonColors.GREEN_FG
        );
        repaint();
    }
}
