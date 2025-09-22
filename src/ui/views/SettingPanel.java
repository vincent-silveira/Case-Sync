package ui.views;

import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.ThemeToggleButton;
import utility.custom_ui_components.labels.BoldLabel;
import ui.root.UserInterfacePanel;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;
import utility.theme.colors.ButtonColors;
import utility.theme.colors.LabelColors;

public class SettingPanel extends javax.swing.JPanel {

    public SettingPanel() {
        initComponents();
        applyTheme();
    }

    private void applyTheme() {

        panel1.setBackground(ThemeManager.SMALL_COMPONENTS_BG_BORDER);
        UserInterfaceHelper.applyBoldLabel(changeThemeLabel, "Change Theme", 20, LabelColors.PRIMARY_LABEL_COLOR);
        ((ThemeToggleButton) changeThemeButton).setText("");
        ((ThemeToggleButton) changeThemeButton).setBackgroundColor(ButtonColors.NAV_HOVER);
    }

    private void changeTheme() {
        ThemeManager.toggleTheme();
        ((ThemeToggleButton) changeThemeButton).applyTheme();
        applyTheme();
        UserInterfacePanel.loadNavigationPanel();
        UserInterfacePanel.loadTitlePanel();
        UserInterfacePanel.loadContentPanel();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel1 = new CustomBackground();
        changeThemeLabel = new BoldLabel();
        changeThemeButton = new ThemeToggleButton();

        setOpaque(false);

        changeThemeButton.setPreferredSize(new java.awt.Dimension(200, 40));
        changeThemeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changeThemeButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(changeThemeLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 197, Short.MAX_VALUE)
                .addComponent(changeThemeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(changeThemeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(changeThemeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(panel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(176, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void changeThemeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changeThemeButtonActionPerformed
        changeTheme();
    }//GEN-LAST:event_changeThemeButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton changeThemeButton;
    private javax.swing.JLabel changeThemeLabel;
    private javax.swing.JPanel panel1;
    // End of variables declaration//GEN-END:variables
}
