package ui.views.card_components.cards;

import ui.views.ViewPanel;
import ui.views.card_components.DisplayCardPanel;
import data.model.Complaint;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.DeleteButton;
import utility.custom_ui_components.buttons.EditButton;
import utility.custom_ui_components.labels.BoldLabel;
import utility.custom_ui_components.labels.LabelWithIcon;
import utility.custom_ui_components.labels.StatusLabel;
import utility.custom_ui_components.labels.WrappingTextArea;
import utility.theme.colors.LabelColors;
import utility.custom_ui_components.image.MakeRoundedProfile;
import dao.base.DeleteDAO;
import dao.base.verify.ComplaintVerificationDAO;
import dao.fetch.FetchFormValues;
import java.awt.Color;
import data.session.GlobalSession;
import javax.swing.Icon;
import data.session.ComplaintSession;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import ui.common.Information.ComplaintDetails;
import utility.others.FormOpener;
import utility.helper.Helper;
import utility.UserInterfaceHelper;

public class ComplaintCard extends CustomBackground {

    private final Integer complaintId;

    private final String complainantPhotoName;
    private final String complainantName;

    private final String topic;
    private final String status;
    private final String complaintType;
    private final String description;
    private final String dateRecorded;
    private final String timeRecorded;

    private final String recordedByPhotoName;
    private final String recordedByName;

    private final String stationName;

    public ComplaintCard(Complaint complaint) {

        this.complaintId = complaint.getComplaintId();

        this.complainantPhotoName = complaint.getComplainantPhoto();
        this.complainantName = complaint.getComplainantName();

        this.topic = complaint.getTopic();
        this.status = complaint.getStatus();
        this.complaintType = complaint.getType();
        this.description = complaint.getDescription();
        this.dateRecorded = complaint.getDateRecorded();
        this.timeRecorded = complaint.getTimeRecorded();

        this.recordedByPhotoName = complaint.getRecordedByPhoto();
        this.recordedByName = complaint.getRecordedByName();

        this.stationName = complaint.getStationName();

        initComponents();
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Call the viewCard method when the card is clicked
                System.out.println("Complaint id : " + complaintId);
                viewCard(complaintId, ComplaintCard.this);
            }
        });
        applyTheme();
    }

    private void applyTheme() {
        Color solidLabelColor = LabelColors.SOLID_LABEL_COLOR;
        Color primaryLabelColor = LabelColors.PRIMARY_LABEL_COLOR;
        Color secondaryLabelColor = LabelColors.SECONDARY_LABEL_COLOR;

        UserInterfaceHelper.applyBoldLabel(complaintTopicLabel, topic, 20, solidLabelColor);

        UserInterfaceHelper.applyStatusLabel(complaintStatusLabel, status, 15);

        Icon complainantPhoto = new MakeRoundedProfile(complainantPhotoName, 60, 60);
        complainantPhotoLabel.setIcon(complainantPhoto);

        UserInterfaceHelper.applyBoldLabel(complainantLabel, "Complainant", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(complainantNameLabel, complainantName, 15, primaryLabelColor);

        Icon recordedByPhoto = new MakeRoundedProfile(recordedByPhotoName, 60, 60);
        officerPhotoLabel.setIcon(recordedByPhoto);

        UserInterfaceHelper.applyBoldLabel(officerLabel, "Registered By", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(officerNameLabel, recordedByName, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(typeLabel, "Type:", "type", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(complaintTypeLabel, complaintType, 15, primaryLabelColor);

        if (GlobalSession.role.equalsIgnoreCase("Admin")) {
            UserInterfaceHelper.applyLabelWithIcon(stationLabel, "Station:", "station", 15, secondaryLabelColor);
            UserInterfaceHelper.applyBoldLabel(stationNameLabel, stationName, 15, primaryLabelColor);
        }

        UserInterfaceHelper.applyLabelWithIcon(dateTimeLabel, "Recorded:", "calendar", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(dateTimeValueLabel, dateRecorded + ", " + timeRecorded, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(descriptionLabel, "Description:", "description", 15, secondaryLabelColor);
        UserInterfaceHelper.applyWrappingTextArea(descriptionValueLabel, description, 15, primaryLabelColor);

        // Admin specific: Hide edit and delete buttons
        if (GlobalSession.role.equalsIgnoreCase("Admin")) {
            editButton.setVisible(false);
            deleteButton.setVisible(false);
        }
        
        if (GlobalSession.isViewingComplaints){
            editButton.setVisible(false);
            deleteButton.setVisible(false);
        }
    }

    // Edit Button Action
    private void editComplaint() {
        Complaint complaint = FetchFormValues.getComplaintById(complaintId);

        if (complaint != null) {
            ComplaintSession.complaintId = complaint.getComplaintId();
            ComplaintSession.complainantId = complaint.getComplainantId();
            ComplaintSession.fullName = complaint.getComplainantName();
            ComplaintSession.photo = complaint.getComplainantPhoto();
            ComplaintSession.topic = complaint.getTopic();
            ComplaintSession.type = complaint.getType();
            ComplaintSession.description = complaint.getDescription();

            GlobalSession.complaintPage = DisplayCardPanel.getCurrentPage();
            FormOpener.openComplaintForm("Edit");
        } else {
            Helper.showError("Complaint not found for ID: " + complaintId);
        }

    }

    // Delete Button Action
    private void deleteComplaint() {
        if (Helper.showConfirmation("Are you sure you want to delete this complaint?")) {
            if (ComplaintVerificationDAO.isComplaintDeletable(complaintId)) {
                boolean deleted = DeleteDAO.deleteComplaint(complaintId);
                Helper.handleAfterDeletion(
                    deleted,
                    () -> {
                        GlobalSession.complaintPage = DisplayCardPanel.getCurrentPage();
                        ViewPanel.initDisplayCardPanel();
                    },
                    "Complaint deleted successfully!",
                    "Failed to delete complaint."
                );
            } else {
                Helper.showError("Cannot delete complaint because it is referenced in one or more records.");
            }
        }
    }

    // View all complaint details
    public static void viewCard(Integer complaintId, CustomBackground parent) {
        ComplaintDetails complaintDetailsDialog = new ComplaintDetails(parent, true, complaintId);
        complaintDetailsDialog.setVisible(true);
        complaintDetailsDialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
               GlobalSession.isViewingComplaints = false;
            }
        });
        
    }

   

    

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        complaintTopicLabel = new BoldLabel();
        complaintStatusLabel = new StatusLabel();
        editButton = new EditButton();
        deleteButton = new DeleteButton();
        complainantPhotoLabel = new javax.swing.JLabel();
        complainantLabel = new BoldLabel();
        complainantNameLabel = new BoldLabel();
        typeLabel = new LabelWithIcon();
        complaintTypeLabel = new BoldLabel();
        officerPhotoLabel = new javax.swing.JLabel();
        officerLabel = new BoldLabel();
        officerNameLabel = new BoldLabel();
        stationLabel = new LabelWithIcon();
        stationNameLabel = new BoldLabel();
        dateTimeLabel = new LabelWithIcon();
        dateTimeValueLabel = new BoldLabel();
        descriptionValueLabel = new WrappingTextArea();
        descriptionLabel = new LabelWithIcon();

        complaintTopicLabel.setBackground(new java.awt.Color(255, 204, 0));
        complaintTopicLabel.setPreferredSize(new java.awt.Dimension(0, 35));

        complaintStatusLabel.setPreferredSize(new java.awt.Dimension(0, 32));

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

        complainantPhotoLabel.setPreferredSize(new java.awt.Dimension(60, 60));

        complainantLabel.setPreferredSize(new java.awt.Dimension(260, 20));
        complainantLabel.setRequestFocusEnabled(false);

        complainantNameLabel.setPreferredSize(new java.awt.Dimension(260, 20));

        typeLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        complaintTypeLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        officerPhotoLabel.setPreferredSize(new java.awt.Dimension(60, 60));

        officerLabel.setPreferredSize(new java.awt.Dimension(260, 20));

        officerNameLabel.setPreferredSize(new java.awt.Dimension(260, 20));

        stationLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        stationNameLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        dateTimeLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        dateTimeValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(complaintTopicLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(complaintStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(typeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(complaintTypeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(complainantPhotoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(complainantLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(complainantNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(stationLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, 0)
                                .addComponent(stationNameLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(officerPhotoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(officerNameLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(officerLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(dateTimeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(descriptionLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(descriptionValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 583, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(dateTimeValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 611, Short.MAX_VALUE)))))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(editButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(deleteButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(complaintTopicLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(complaintStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(complainantPhotoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(officerPhotoLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(officerLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(officerNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(complainantLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(complainantNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(6, 6, 6)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(complaintTypeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(typeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(stationNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(stationLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dateTimeValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dateTimeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(descriptionValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(descriptionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
        editComplaint();
    }//GEN-LAST:event_editButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        deleteComplaint();
    }//GEN-LAST:event_deleteButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel complainantLabel;
    private javax.swing.JLabel complainantNameLabel;
    private javax.swing.JLabel complainantPhotoLabel;
    private javax.swing.JLabel complaintStatusLabel;
    private javax.swing.JLabel complaintTopicLabel;
    private javax.swing.JLabel complaintTypeLabel;
    private javax.swing.JLabel dateTimeLabel;
    private javax.swing.JLabel dateTimeValueLabel;
    private javax.swing.JButton deleteButton;
    private javax.swing.JLabel descriptionLabel;
    private javax.swing.JLabel descriptionValueLabel;
    private javax.swing.JButton editButton;
    private javax.swing.JLabel officerLabel;
    private javax.swing.JLabel officerNameLabel;
    private javax.swing.JLabel officerPhotoLabel;
    private javax.swing.JLabel stationLabel;
    private javax.swing.JLabel stationNameLabel;
    private javax.swing.JLabel typeLabel;
    // End of variables declaration//GEN-END:variables
}
