package utility.custom_ui_components.buttons;

import java.awt.Color;
import utility.theme.colors.ButtonColors;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.ImageIcon;

public final class BlueIconButtonWithBorder extends ColoredButton {
    
    private Color borderColor = ButtonColors.GREEN_BG; 
    private boolean isSelected = false;
    
    public BlueIconButtonWithBorder(String icon) {
        super();
        applyTheme();
        setButtonIcon(new ImageIcon(getClass().getResource("/assets/navigation-bar-logo/"+icon+".png")));
        Dimension size = getPreferredSize();
        setSize(size);
    }
    
    public void isSelectedButton(boolean selected) {
        this.isSelected = selected;
        repaint(); 
    }
    
    public boolean isSelected() {
        return isSelected;
    }
    
    public void applyTheme() {
        setButtonColors(
            ButtonColors.BLUE_BG,
            ButtonColors.BLUE_HOVER,
            ButtonColors.BLUE_FG
        );
        repaint();
    }
    
     @Override
    protected void paintComponent(Graphics g) {
        // Always call parent’s paintComponent to preserve its painting logic
        super.paintComponent(g);
        
        // Draw border only if the button is selected
        if (isSelected) {
            g.setColor(borderColor);
            g.drawRect(0, 0, getWidth() - 1, getHeight() - 1); // Draw 1-pixel border
        }
        // If not selected, parent’s paintComponent (called above) handles the rendering
    }
    
    // Setter for border color (optional)
    public void setBorderColor(Color color) {
        this.borderColor = color;
        if (isSelected) {
            repaint(); // Repaint only if selected to show new border color
        }
    }
    
    // Getter for border color (optional)
    public Color getBorderColor() {
        return borderColor;
    }
}
