package ui.layout;

import utility.custom_ui_components.labels.BoldLabel;
import utility.theme.colors.LabelColors;
import utility.custom_ui_components.image.MakeRoundedProfile;
import data.session.GlobalSession;
import javax.swing.Icon;

public class TitlePanel extends javax.swing.JPanel {

    public TitlePanel() {
        initComponents();
        applyTheme();
    }

    public static void applyTheme() {
        //LabelColors.applyTheme();
        // main label
        ((BoldLabel) mainLabel).setTextContent(GlobalSession.currentPanelName + " Overview");
        ((BoldLabel) mainLabel).setFontSize(27);
        ((BoldLabel) mainLabel).setFontColor(LabelColors.SOLID_LABEL_COLOR);

        // sub label
        ((BoldLabel) subLabel).setTextContent(GlobalSession.role + " - " + GlobalSession.currentUser);
        ((BoldLabel) subLabel).setFontSize(16);
        ((BoldLabel) subLabel).setFontColor(LabelColors.DISABLED_LABEL_COLOR);

        // icon
        Icon userPhoto = new MakeRoundedProfile(GlobalSession.currentUserImage, 60, 60);
        userImageLabel.setIcon(userPhoto);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        mainLabel = new BoldLabel();
        subLabel = new BoldLabel();
        userImageLabel = new javax.swing.JLabel();

        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(1116, 100));
        setLayout(new java.awt.BorderLayout());

        background.setOpaque(false);

        userImageLabel.setPreferredSize(new java.awt.Dimension(60, 60));

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(mainLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(subLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 546, Short.MAX_VALUE)
                .addComponent(userImageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addComponent(mainLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(subLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(userImageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20))
        );

        add(background, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private static javax.swing.JLabel mainLabel;
    private static javax.swing.JLabel subLabel;
    private static javax.swing.JLabel userImageLabel;
    // End of variables declaration//GEN-END:variables
}
