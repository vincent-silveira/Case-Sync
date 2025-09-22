package ui.views.card_components.cards;

import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.DeleteButton;
import utility.custom_ui_components.buttons.EditButton;
import utility.custom_ui_components.labels.BoldLabel;
import utility.custom_ui_components.labels.LabelWithIcon;
import utility.custom_ui_components.labels.StatusLabel;
import utility.theme.colors.LabelColors;
import data.model.Officer;
import utility.custom_ui_components.image.MakeRoundedProfile;
import utility.helper.Helper;
import ui.views.ViewPanel;
import ui.views.card_components.DisplayCardPanel;
import dao.base.DeleteDAO;
import dao.fetch.FetchFormValues;
import dao.base.verify.OfficerVerificationDAO;
import java.awt.Color;
import data.session.OfficerSession;
import javax.swing.Icon;
import data.session.GlobalSession;
import utility.others.FormOpener;
import utility.UserInterfaceHelper;

public class OfficerCard extends CustomBackground {

    private final String imageName;
    private final String fullName;
    private final Integer officerId;
    private final String badgeNumber;
    private final String rank;
    private final String stationName;
    private final String status;

    public OfficerCard(Officer officer) {

        this.imageName = officer.getPhoto();
        this.fullName = officer.getFullName();
        this.officerId = officer.getOfficerId();
        this.badgeNumber = officer.getBadgeNumber();
        this.rank = officer.getRankName();
        this.stationName = officer.getStationName();
        this.status = officer.getStatus();

        initComponents();
        applyTheme();
    }

    private void applyTheme() {
        Color solidLabelColor = LabelColors.SOLID_LABEL_COLOR;
        Color primaryLabelColor = LabelColors.PRIMARY_LABEL_COLOR;
        Color secondaryLabelColor = LabelColors.SECONDARY_LABEL_COLOR;

        Icon officerPhoto = new MakeRoundedProfile(imageName, 80, 80);
        imageLabel.setIcon(officerPhoto);

        UserInterfaceHelper.applyBoldLabel(officerNameLabel, fullName, 20, solidLabelColor);
        UserInterfaceHelper.applyStatusLabel(officerStatusLabel, status, 15);

        UserInterfaceHelper.applyLabelWithIcon(badgeLabel, "Badge: ", "badge", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(badgeValueLabel, badgeNumber, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(officerRankLabel, "Rank: ", "rank", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(officerRankValueLabel, rank, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(officerStationLabel, "Station: ", "station", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(officerStationValueLabel, stationName, 15, primaryLabelColor);
    }

    // Edit Button Action
    private void editOfficer() {
        Officer officer = FetchFormValues.getOfficerById(officerId);

        if (officer != null) {
            OfficerSession.officerId = officer.getOfficerId();
            OfficerSession.fullName = officer.getFullName();
            OfficerSession.personId = officer.getPersonId();
            OfficerSession.photo = officer.getPhoto();
            OfficerSession.stationId = officer.getStationId();
            OfficerSession.stationName = officer.getStationName();
            OfficerSession.badgeNumber = officer.getBadgeNumber();
            OfficerSession.rank = officer.getRankName();
            OfficerSession.dateOfJoining = officer.getDateOfJoining();

            GlobalSession.officerPage = DisplayCardPanel.getCurrentPage();
            FormOpener.openOfficerForm("Edit");
        } else {
            Helper.showError("Officer not found for ID: " + officerId);
        }
    }

    // Delete Button Action
    private void deleteOfficer() {
        if (Helper.showConfirmation("Are you sure you want to delete this officer?")) {
            if (OfficerVerificationDAO.isOfficerDeletable(officerId)) {
                boolean deleted = DeleteDAO.deleteOfficer(officerId);
                Helper.handleAfterDeletion(
                    deleted,
                    () -> {
                        GlobalSession.officerPage = DisplayCardPanel.getCurrentPage();
                        ViewPanel.initDisplayCardPanel();
                    },
                    "Officer deleted successfully!",
                    "Failed to delete officer."
                );
            } else {
                Helper.showError("Cannot delete officer, because they are referenced in one or more records.");
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        imageLabel = new javax.swing.JLabel();
        officerNameLabel = new BoldLabel();
        officerStatusLabel = new StatusLabel();
        badgeLabel = new LabelWithIcon();
        badgeValueLabel = new BoldLabel();
        officerRankLabel = new LabelWithIcon();
        officerStationLabel = new LabelWithIcon();
        editButton = new EditButton();
        deleteButton = new DeleteButton();
        officerRankValueLabel = new BoldLabel();
        officerStationValueLabel = new BoldLabel();

        setMinimumSize(new java.awt.Dimension(500, 224));
        setPreferredSize(new java.awt.Dimension(500, 224));

        imageLabel.setPreferredSize(new java.awt.Dimension(80, 80));

        officerNameLabel.setBackground(new java.awt.Color(255, 204, 0));
        officerNameLabel.setPreferredSize(new java.awt.Dimension(0, 30));

        officerStatusLabel.setPreferredSize(new java.awt.Dimension(0, 32));

        badgeLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        badgeValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        officerRankLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        officerStationLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        editButton.setPreferredSize(new java.awt.Dimension(40, 35));
        editButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editButtonActionPerformed(evt);
            }
        });

        deleteButton.setPreferredSize(new java.awt.Dimension(40, 35));
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });

        officerRankValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        officerStationValueLabel.setPreferredSize(new java.awt.Dimension(360, 20));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(officerStationLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(imageLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(badgeLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(officerRankLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(badgeValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(officerNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(officerStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(officerRankValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(officerStationValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(imageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(officerNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(8, 8, 8)
                                .addComponent(officerStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(badgeValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(badgeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(officerRankLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(officerRankValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(officerStationValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(officerStationLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
        editOfficer();
    }//GEN-LAST:event_editButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        deleteOfficer();
    }//GEN-LAST:event_deleteButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel badgeLabel;
    private javax.swing.JLabel badgeValueLabel;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton editButton;
    private javax.swing.JLabel imageLabel;
    private javax.swing.JLabel officerNameLabel;
    private javax.swing.JLabel officerRankLabel;
    private javax.swing.JLabel officerRankValueLabel;
    private javax.swing.JLabel officerStationLabel;
    private javax.swing.JLabel officerStationValueLabel;
    private javax.swing.JLabel officerStatusLabel;
    // End of variables declaration//GEN-END:variables
}
