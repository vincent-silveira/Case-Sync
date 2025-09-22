package ui.root;

import data.session.GlobalSession;
import ui.layout.NavigationBarPanel;
import ui.layout.TitlePanel;
import javax.swing.BorderFactory;
import utility.theme.ThemeManager;

public class UserInterfacePanel extends javax.swing.JPanel {

    public UserInterfacePanel() {
        initComponents();
        loadNavigationPanel();
        loadTitlePanel();
        loadContentPanel();
    }

    public static void loadNavigationPanel() {
        navigationPanel.removeAll();
        navigationPanel.add(new NavigationBarPanel());
        navigationPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, ThemeManager.BORDER_COLOR));
        navigationPanel.revalidate();
        navigationPanel.repaint();
    }

    public static void loadTitlePanel() {
        titlePanel.removeAll();
        titlePanel.setBackground(ThemeManager.PRIMARY_BG);
        titlePanel.add(new TitlePanel());
        titlePanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.BORDER_COLOR));
    }

    public static void loadContentPanel() {
        contentPanel.removeAll();
        contentPanel.setBackground(ThemeManager.PRIMARY_BG);
        contentPanel.add(GlobalSession.currentPanel);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        navigationPanel = new javax.swing.JPanel();
        titlePanel = new javax.swing.JPanel();
        contentPanel = new javax.swing.JPanel();

        setPreferredSize(new java.awt.Dimension(1136, 768));
        setLayout(new java.awt.BorderLayout());

        background.setOpaque(false);

        navigationPanel.setBackground(null);
        navigationPanel.setPreferredSize(new java.awt.Dimension(250, 768));
        navigationPanel.setLayout(new java.awt.BorderLayout());

        titlePanel.setMinimumSize(new java.awt.Dimension(0, 100));
        titlePanel.setPreferredSize(new java.awt.Dimension(0, 100));
        titlePanel.setLayout(new java.awt.BorderLayout());

        contentPanel.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addComponent(navigationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, 886, Short.MAX_VALUE)
                    .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(navigationPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addComponent(titlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        add(background, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private static javax.swing.JPanel contentPanel;
    private static javax.swing.JPanel navigationPanel;
    private static javax.swing.JPanel titlePanel;
    // End of variables declaration//GEN-END:variables
}
