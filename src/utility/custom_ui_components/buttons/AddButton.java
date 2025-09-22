package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;
import java.awt.Dimension;
import javax.swing.ImageIcon;

public final class AddButton extends ColoredButton {

    public AddButton() {
        super();
        applyTheme();
        setButtonIcon(new ImageIcon(getClass().getResource("/assets/button-icons/add.png")));
        Dimension size = getPreferredSize();
        setSize(size);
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
