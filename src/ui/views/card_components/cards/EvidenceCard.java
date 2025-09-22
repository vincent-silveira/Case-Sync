package ui.views.card_components.cards;

import ui.views.ViewPanel;
import ui.views.card_components.DisplayCardPanel;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.DeleteButton;
import utility.custom_ui_components.buttons.EditButton;
import utility.custom_ui_components.labels.BoldLabel;
import utility.custom_ui_components.labels.LabelWithIcon;
import utility.custom_ui_components.labels.WrappingTextArea;
import dao.base.DeleteDAO;
import dao.fetch.FetchFormValues;
import java.awt.Color;
import javax.swing.BorderFactory;
import utility.theme.colors.LabelColors;
import data.model.Evidence;
import data.session.EvidenceSession;
import data.session.GlobalSession;
import java.awt.Dimension;
import utility.others.FormOpener;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;

public class EvidenceCard extends CustomBackground {

    private final Integer evidenceId;
    private final String title;
    private final String description;
    private final String type;
    private final String storageLocation;

    private final String complaintTopic;
    private final String complaintType;

    public EvidenceCard(Evidence evidence) {
        this.evidenceId = evidence.getEvidenceId();
        this.title = evidence.getTitle();
        this.description = evidence.getDescription();
        this.type = evidence.getType();
        this.storageLocation = evidence.getStorageLocation();

        this.complaintTopic = evidence.getComplaintTopic();
        this.complaintType = evidence.getComplaintType();

        initComponents();
        applyTheme();
    }

    private void applyTheme() {
        Color solidLabelColor = LabelColors.SOLID_LABEL_COLOR;
        Color primaryLabelColor = LabelColors.PRIMARY_LABEL_COLOR;
        Color secondaryLabelColor = LabelColors.SECONDARY_LABEL_COLOR;

        evidenceDetailsPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.BORDER_COLOR));

        UserInterfaceHelper.applyBoldLabel(titleLabel, title, 20, solidLabelColor);
        UserInterfaceHelper.applyBoldLabel(complaintDetailsLabel, "Complaint Details", 18, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(typeLabel, "Evidence Type:", "evidence-type", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(typeValueLabel, type, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(storedAtLabel, "Storage Location:", "storage", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(storedAtValueLabel, storageLocation, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(complaintTopicLabel, "Topic:", "topic", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(complaintTopicValueLabel, complaintTopic, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(complaintTypeLabel, "Type:", "type", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(complaintTypeValueLabel, complaintType, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(descriptionLabel, "Description:", "description", 15, secondaryLabelColor);
        UserInterfaceHelper.applyWrappingTextArea((WrappingTextArea) descriptionValueLabel, description, 15, solidLabelColor);
        
        if (GlobalSession.isViewingComplaints){
            editButton.setVisible(false);
            deleteButton.setVisible(false);
            Dimension viewDimension = new Dimension(500, 250);
            evidenceDetailsPanel.setBorder(null);
            complaintDetilsPanel.setVisible(false);
            this.setPreferredSize(viewDimension);
        }
    }

    // Edit Button Action
    private void editEvidence() {
        Evidence evidence = FetchFormValues.getEvidenceById(evidenceId);

        if (evidence != null) {

            EvidenceSession.evidenceId = evidence.getEvidenceId();
            EvidenceSession.complaintId = evidence.getComplaintId();
            EvidenceSession.title = evidence.getTitle();
            EvidenceSession.type = evidence.getType();
            EvidenceSession.storageLocation = evidence.getStorageLocation();
            EvidenceSession.description = evidence.getDescription();
            EvidenceSession.complaintTopic = evidence.getComplaintTopic();

            GlobalSession.evidencePage = DisplayCardPanel.getCurrentPage();
            FormOpener.openEvidenceForm("Edit");
        } else {
            Helper.showError("Evidence not found for ID: " + evidenceId);
        }
    }

    // Delete Button Action
    private void deleteEvidence() {
        if (Helper.showConfirmation("Are you sure you want to delete this evidence?")) {
            boolean deleted = DeleteDAO.deleteEvidence(evidenceId);
            Helper.handleAfterDeletion(
                deleted,
                () -> {
                    GlobalSession.evidencePage = DisplayCardPanel.getCurrentPage();
                    ViewPanel.initDisplayCardPanel();
                },
                "Evidence deleted successfully!",
                "Failed to delete evidence."
            );
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        evidenceDetailsPanel = new javax.swing.JPanel();
        typeValueLabel = new BoldLabel();
        typeLabel = new LabelWithIcon();
        titleLabel = new BoldLabel();
        deleteButton = new DeleteButton();
        editButton = new EditButton();
        descriptionValueLabel = new WrappingTextArea();
        storedAtValueLabel = new BoldLabel();
        storedAtLabel = new LabelWithIcon();
        descriptionLabel = new LabelWithIcon();
        complaintDetilsPanel = new javax.swing.JPanel();
        complaintTopicLabel = new LabelWithIcon();
        complaintTopicValueLabel = new BoldLabel();
        complaintTypeLabel = new LabelWithIcon();
        complaintTypeValueLabel = new BoldLabel();
        complaintDetailsLabel = new BoldLabel();

        setPreferredSize(new java.awt.Dimension(500, 357));

        evidenceDetailsPanel.setOpaque(false);

        typeValueLabel.setPreferredSize(new java.awt.Dimension(260, 20));

        typeLabel.setPreferredSize(new java.awt.Dimension(260, 20));

        titleLabel.setBackground(new java.awt.Color(255, 204, 0));
        titleLabel.setPreferredSize(new java.awt.Dimension(0, 30));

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

        storedAtValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        storedAtLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        javax.swing.GroupLayout evidenceDetailsPanelLayout = new javax.swing.GroupLayout(evidenceDetailsPanel);
        evidenceDetailsPanel.setLayout(evidenceDetailsPanelLayout);
        evidenceDetailsPanelLayout.setHorizontalGroup(
            evidenceDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(evidenceDetailsPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(evidenceDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(evidenceDetailsPanelLayout.createSequentialGroup()
                        .addComponent(descriptionLabel)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(evidenceDetailsPanelLayout.createSequentialGroup()
                        .addGroup(evidenceDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(evidenceDetailsPanelLayout.createSequentialGroup()
                                .addGroup(evidenceDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(storedAtLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(typeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(evidenceDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(typeValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(evidenceDetailsPanelLayout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(storedAtValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                            .addGroup(evidenceDetailsPanelLayout.createSequentialGroup()
                                .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(18, 18, 18)
                                .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(evidenceDetailsPanelLayout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(descriptionValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(30, 30, 30))))
        );
        evidenceDetailsPanelLayout.setVerticalGroup(
            evidenceDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(evidenceDetailsPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(evidenceDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(evidenceDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(typeValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(typeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(evidenceDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(storedAtValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(storedAtLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(descriptionLabel)
                .addGap(0, 0, 0)
                .addComponent(descriptionValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        complaintDetilsPanel.setOpaque(false);

        complaintTopicLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        complaintTopicValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        complaintTypeLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        complaintTypeValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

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
                            .addComponent(complaintTypeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(complaintTopicLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(complaintTopicValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(complaintTypeValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(30, 30, 30))
        );
        complaintDetilsPanelLayout.setVerticalGroup(
            complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, complaintDetilsPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(complaintDetailsLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(complaintTopicLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(complaintTopicValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(complaintTypeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(complaintTypeValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(evidenceDetailsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(complaintDetilsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(evidenceDetailsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(complaintDetilsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        deleteEvidence();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
        editEvidence();
    }//GEN-LAST:event_editButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel complaintDetailsLabel;
    private javax.swing.JPanel complaintDetilsPanel;
    private javax.swing.JLabel complaintTopicLabel;
    private javax.swing.JLabel complaintTopicValueLabel;
    private javax.swing.JLabel complaintTypeLabel;
    private javax.swing.JLabel complaintTypeValueLabel;
    private javax.swing.JButton deleteButton;
    private javax.swing.JLabel descriptionLabel;
    private javax.swing.JLabel descriptionValueLabel;
    private javax.swing.JButton editButton;
    private javax.swing.JPanel evidenceDetailsPanel;
    private javax.swing.JLabel storedAtLabel;
    private javax.swing.JLabel storedAtValueLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel typeLabel;
    private javax.swing.JLabel typeValueLabel;
    // End of variables declaration//GEN-END:variables
}
