package utility.custom_ui_components.buttons;

import utility.theme.colors.ButtonColors;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class NavigationBarButton extends ColoredButton {

    private boolean isSelected = false;
    private Color defaultColor;
    private Color hoverColor;
    private Color selectedColor;

    public NavigationBarButton() {
        super();
        initialize(null);
    }

    public NavigationBarButton(String text, String iconName) {
        super(text);
        initialize(iconName);
    }

    private void initialize(String iconName) {
        defaultColor = ButtonColors.TRANSPARENT;
        setHorizontalAlignment(SwingConstants.LEFT);
        setHorizontalTextPosition(SwingConstants.RIGHT);
        setIconTextGap(15);
        setBorder(new EmptyBorder(12, 16, 12, 12));

        applyTheme();

        if (iconName != null) {
            setIconFromName(iconName);
        }

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!isSelected) {
                    setBackgroundColor(hoverColor);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!isSelected) {
                    setBackgroundColor(defaultColor);
                }
            }
        });
    }

    public void setTextAndIcon(String text, String iconName) {
        setText(text);
        setIconFromName(iconName);
    }

    public void applyTheme() {
        hoverColor = ButtonColors.NAV_HOVER;
        selectedColor = ButtonColors.NAV_SELECTED;

        setButtonColors(defaultColor, hoverColor, ButtonColors.NAV_FG);

        if (isSelected) {
            setBackgroundColor(selectedColor);
        } else {
            setBackgroundColor(defaultColor);
        }
    }

    public void setSelected() {
        isSelected = true;
        setBackgroundColor(selectedColor);
        repaint();
        revalidate();
    }

    public void setUnselected() {
        isSelected = false;
        setBackgroundColor(defaultColor);
        repaint();
        revalidate();
    }

    public boolean isSelectedNav() {
        return isSelected;
    }

    public void setIconFromName(String iconName) {
        ImageIcon icon = new ImageIcon(getClass().getResource("/assets/navigation-bar-logo/" + iconName + ".png"));
        setButtonIcon(icon);
    }

    public void setIconFromPath(String fullPath) {
        ImageIcon icon = new ImageIcon(fullPath);
        setButtonIcon(icon);
    }
}
