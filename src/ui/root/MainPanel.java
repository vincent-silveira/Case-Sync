package ui.root;

import javax.swing.JFrame;
import javax.swing.JPanel;
import utility.theme.ThemeManager;

public class MainPanel extends javax.swing.JFrame {

    public static MainPanel mainPanel;

    public MainPanel() {
        setUndecorated(true);
        initComponents();
        initalizeUI();
    }

    // init UI
    private void initalizeUI() {
        // Apply full screen and theme
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        ThemeManager.applyFlatLafTheme();

        // Clear content and set new panel
        JPanel loginPanel = new LoginPanel();
        insertPanel(loginPanel);
    }

    public void insertPanel(JPanel panel) {
        getContentPane().removeAll(); // safer than this.removeAll()

        getContentPane().add(panel); // Add to content pane
        getContentPane().revalidate();
        getContentPane().repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String[] args) {

        mainPanel = new MainPanel();
        mainPanel.setVisible(true);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
