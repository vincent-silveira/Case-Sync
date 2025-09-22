package ui.views.card_components.cards;

import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.DeleteButton;
import utility.custom_ui_components.buttons.EditButton;
import utility.custom_ui_components.labels.BoldLabel;
import utility.custom_ui_components.labels.LabelWithIcon;
import utility.custom_ui_components.labels.StatusLabel;
import utility.theme.colors.LabelColors;
import utility.helper.Helper;
import ui.views.ViewPanel;
import ui.views.card_components.DisplayCardPanel;
import dao.base.DeleteDAO;
import dao.fetch.FetchFormValues;
import dao.base.verify.StationVerificationDAO;
import java.awt.Color;
import data.model.Station;
import data.session.GlobalSession;
import data.session.StationSession;
import utility.others.FormOpener;
import utility.UserInterfaceHelper;

public class StationCard extends CustomBackground {

    private final Integer stationId;
    private final String stationName;
    private final String status;
    private final String fullAddress;
    private final String email;
    private final String phone;

    public StationCard(Station station) {

        this.stationId = station.getStationId();
        this.stationName = station.getStationName();
        this.status = station.getStatus();
        this.fullAddress = station.getFullAddress();
        this.email = station.getEmail();
        this.phone = station.getPhone();

        initComponents();

        applyTheme();
    }

    private void applyTheme() {
        Color solidLabelColor = LabelColors.SOLID_LABEL_COLOR;
        Color primaryLabelColor = LabelColors.PRIMARY_LABEL_COLOR;
        Color secondaryLabelColor = LabelColors.SECONDARY_LABEL_COLOR;

        UserInterfaceHelper.applyBoldLabel(stationNameLabel, stationName, 20, solidLabelColor);

        UserInterfaceHelper.applyStatusLabel(stationStatusLabel, status, 15);

        UserInterfaceHelper.applyLabelWithIcon(stationAddressLabel, "Address: ", "address", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(stationAddressValueLabel, fullAddress, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(phoneLabel, "Phone: ", "phone", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(phoneValueLabel, phone, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(emailLabel, "Email: ", "email", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(emailValueLabel, email, 15, primaryLabelColor);
    }

    // Edit Button Action
    private void editStation() {
        Station station = FetchFormValues.getStationById(stationId);

        if (station != null) {
            StationSession.stationId = station.getStationId();
            StationSession.stationName = station.getStationName();
            StationSession.state = station.getState();
            StationSession.city = station.getCity();
            StationSession.district = station.getDistrict();
            StationSession.pinCode = station.getPinCode();
            StationSession.email = station.getEmail();
            StationSession.phone = station.getPhone();

            GlobalSession.stationPage = DisplayCardPanel.getCurrentPage();
            FormOpener.openStationForm("Edit");
        } else {
            Helper.showError("Station not found for ID: " + stationId);
        }
    }

    // Delete Button Action
    private void deleteStation() {
        if (Helper.showConfirmation("Are you sure you want to delete this station?")) {
            if (StationVerificationDAO.isStationDeletable(stationId)) {
                boolean deleted = DeleteDAO.deleteStation(stationId);
                Helper.handleAfterDeletion(
                    deleted,
                    () -> {
                        GlobalSession.stationPage = DisplayCardPanel.getCurrentPage();
                        ViewPanel.initDisplayCardPanel();
                    },
                    "Station deleted successfully!",
                    "Failed to delete station."
                );
            } else {
                Helper.showError("Cannot delete station. It is linked to other records.");
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        stationNameLabel = new BoldLabel();
        stationStatusLabel = new StatusLabel();
        stationAddressLabel = new LabelWithIcon();
        phoneLabel = new LabelWithIcon();
        emailLabel = new LabelWithIcon();
        deleteButton = new DeleteButton();
        editButton = new EditButton();
        stationAddressValueLabel = new BoldLabel();
        phoneValueLabel = new BoldLabel();
        emailValueLabel = new BoldLabel();

        setPreferredSize(new java.awt.Dimension(500, 250));

        stationNameLabel.setBackground(new java.awt.Color(255, 204, 0));
        stationNameLabel.setPreferredSize(new java.awt.Dimension(0, 30));

        stationStatusLabel.setPreferredSize(new java.awt.Dimension(0, 32));

        stationAddressLabel.setPreferredSize(new java.awt.Dimension(100, 20));

        phoneLabel.setPreferredSize(new java.awt.Dimension(100, 20));

        emailLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        deleteButton.setPreferredSize(new java.awt.Dimension(40, 35));
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });

        editButton.setPreferredSize(new java.awt.Dimension(40, 35));
        editButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editButtonActionPerformed(evt);
            }
        });

        stationAddressValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        phoneValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        emailValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(stationNameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 348, Short.MAX_VALUE)
                        .addGap(0, 0, 0)
                        .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(stationAddressLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(stationAddressValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(stationStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(emailLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(phoneLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, 0)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(emailValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(phoneValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(stationNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(stationStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(stationAddressValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(stationAddressLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(phoneValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(phoneLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(emailLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailValueLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        deleteStation();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
        editStation();
    }//GEN-LAST:event_editButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton editButton;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JLabel emailValueLabel;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JLabel phoneValueLabel;
    private javax.swing.JLabel stationAddressLabel;
    private javax.swing.JLabel stationAddressValueLabel;
    private javax.swing.JLabel stationNameLabel;
    private javax.swing.JLabel stationStatusLabel;
    // End of variables declaration//GEN-END:variables
}
