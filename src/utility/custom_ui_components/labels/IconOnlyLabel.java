package utility.custom_ui_components.labels;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public final class IconOnlyLabel extends JLabel {

    public IconOnlyLabel() {
        setHorizontalAlignment(CENTER);
        setVerticalAlignment(CENTER);
        setText(null);
    }

    public IconOnlyLabel(String iconPath) {
        this();
        setIconPath(iconPath);
    }

    public void setIconPath(String iconPath) {
        if (iconPath != null && !iconPath.isEmpty()) {
            setIcon(new ImageIcon(getClass().getResource(iconPath)));
        } else {
            System.out.println("Icon not found");
            setIcon(null);
        }
    }
}
