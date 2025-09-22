package ui.views.card_components.cards;

import ui.views.ViewPanel;
import ui.views.card_components.DisplayCardPanel;
import data.model.Suspect;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.DeleteButton;
import utility.custom_ui_components.buttons.EditButton;
import utility.custom_ui_components.labels.BoldLabel;
import utility.custom_ui_components.labels.LabelWithIcon;
import utility.theme.colors.LabelColors;
import utility.custom_ui_components.image.MakeRoundedProfile;
import dao.base.DeleteDAO;
import dao.fetch.FetchFormValues;
import java.awt.Color;
import javax.swing.BorderFactory;
import data.session.GlobalSession;
import javax.swing.Icon;
import data.session.SuspectSession;
import java.awt.Dimension;
import utility.others.FormOpener;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;

public class SuspectCard extends CustomBackground {

    private final Integer suspectId;
    private final String fullName;
    private final String photoName;
    private final String complaintTopic;
    private final String complaintType;

    // private final String complaintTopic;
    public SuspectCard(Suspect suspect) {

        this.suspectId = suspect.getSuspectId();
        this.fullName = suspect.getFullName();
        this.photoName = suspect.getPhoto();
        this.complaintTopic = suspect.getComplaintTopic();
        this.complaintType = suspect.getComplaintType();
        initComponents();
        applyTheme();
    }

    private void applyTheme() {
        suspectDetailsPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.BORDER_COLOR));

        Color solidLabelColor = LabelColors.SOLID_LABEL_COLOR;
        Color secondaryLabelColor = LabelColors.SECONDARY_LABEL_COLOR;
        Color primaryLabelColor = LabelColors.PRIMARY_LABEL_COLOR;

        Icon photo = new MakeRoundedProfile(photoName, 35, 35);
        photoLabel.setIcon(photo);

        UserInterfaceHelper.applyBoldLabel(fullNameLabel, fullName, 20, solidLabelColor);
        UserInterfaceHelper.applyBoldLabel(complaintDetailsLabel, "Complaint Details", 18, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(topicLabel, "Topic:", "topic", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(topicValueLabel, complaintTopic, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon((LabelWithIcon) typeLabel, "Type:", "type", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(typeValueLabel, complaintType, 15, primaryLabelColor);

        if (GlobalSession.role.equalsIgnoreCase("Admin")) {
            editButton.setVisible(false);
            deleteButton.setVisible(false);
        }
        
        if (GlobalSession.isViewingComplaints){
            editButton.setVisible(false);
            deleteButton.setVisible(false);
            suspectDetailsPanel.setBorder(null);
            complaintDetilsPanel.setVisible(false);
            complaintDetilsPanel.removeAll();
//            Dimension susCardDimension = new Dimension(300, 90);
//            suspectDetailsPanel.setSize(susCardDimension);
//            suspectDetailsPanel.setPreferredSize(susCardDimension);
            
        }
    }

    // Edit Button Action
    private void editSuspect() {
        Suspect suspect = FetchFormValues.getSuspectById(suspectId);

        if (suspect != null) {
            SuspectSession.suspectId = suspect.getSuspectId();
            SuspectSession.personId = suspect.getPersonId();
            SuspectSession.fullName = suspect.getFullName();
            SuspectSession.photo = suspect.getPhoto();
            SuspectSession.complaintId = suspect.getComplaintId();
            SuspectSession.complaintTopic = suspect.getComplaintTopic();

            FormOpener.openSuspectForm("Edit");
            GlobalSession.suspectPage = DisplayCardPanel.getCurrentPage();
        } else {
            Helper.showError("Suspect not found for ID: " + suspectId);
        }
    }

    // Delete Button Action
    private void deleteSuspect() {
        if (Helper.showConfirmation("Are you sure you want to delete this suspect?")) {
            boolean deleted = DeleteDAO.deleteSuspect(suspectId);
            Helper.handleAfterDeletion(
                    deleted,
                    () -> {
                        GlobalSession.suspectPage = DisplayCardPanel.getCurrentPage();
                        ViewPanel.initDisplayCardPanel();
                    },
                    "Suspect deleted successfully!",
                    "Failed to delete suspect."
            );
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        suspectDetailsPanel = new javax.swing.JPanel();
        photoLabel = new javax.swing.JLabel();
        fullNameLabel = new BoldLabel();
        deleteButton = new DeleteButton();
        editButton = new EditButton();
        complaintDetilsPanel = new javax.swing.JPanel();
        topicLabel = new LabelWithIcon();
        topicValueLabel = new BoldLabel();
        typeLabel = new LabelWithIcon();
        typeValueLabel = new BoldLabel();
        complaintDetailsLabel = new BoldLabel();

        suspectDetailsPanel.setOpaque(false);

        photoLabel.setPreferredSize(new java.awt.Dimension(35, 35));

        fullNameLabel.setPreferredSize(new java.awt.Dimension(260, 35));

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

        javax.swing.GroupLayout suspectDetailsPanelLayout = new javax.swing.GroupLayout(suspectDetailsPanel);
        suspectDetailsPanel.setLayout(suspectDetailsPanelLayout);
        suspectDetailsPanelLayout.setHorizontalGroup(
            suspectDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(suspectDetailsPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(photoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15)
                .addComponent(fullNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        suspectDetailsPanelLayout.setVerticalGroup(
            suspectDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(suspectDetailsPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(suspectDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(photoLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(fullNameLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(deleteButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(editButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(25, 25, 25))
        );

        complaintDetilsPanel.setOpaque(false);

        topicLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        topicValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        typeLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        typeValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        javax.swing.GroupLayout complaintDetilsPanelLayout = new javax.swing.GroupLayout(complaintDetilsPanel);
        complaintDetilsPanel.setLayout(complaintDetilsPanelLayout);
        complaintDetilsPanelLayout.setHorizontalGroup(
            complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(complaintDetilsPanelLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(complaintDetailsLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(complaintDetilsPanelLayout.createSequentialGroup()
                        .addGroup(complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(typeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(topicLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(topicValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(typeValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(30, 30, 30))
        );
        complaintDetilsPanelLayout.setVerticalGroup(
            complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, complaintDetilsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(complaintDetailsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addGroup(complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(topicLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(topicValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(typeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(typeValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(suspectDetailsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(complaintDetilsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(suspectDetailsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(complaintDetilsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        deleteSuspect();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
        editSuspect();
    }//GEN-LAST:event_editButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel complaintDetailsLabel;
    private javax.swing.JPanel complaintDetilsPanel;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton editButton;
    private javax.swing.JLabel fullNameLabel;
    private javax.swing.JLabel photoLabel;
    private javax.swing.JPanel suspectDetailsPanel;
    private javax.swing.JLabel topicLabel;
    private javax.swing.JLabel topicValueLabel;
    private javax.swing.JLabel typeLabel;
    private javax.swing.JLabel typeValueLabel;
    // End of variables declaration//GEN-END:variables
}
