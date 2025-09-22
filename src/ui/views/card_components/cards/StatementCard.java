package ui.views.card_components.cards;

import ui.views.ViewPanel;
import ui.views.card_components.DisplayCardPanel;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.DeleteButton;
import utility.custom_ui_components.buttons.EditButton;
import utility.custom_ui_components.labels.BoldLabel;
import utility.custom_ui_components.labels.LabelWithIcon;
import utility.custom_ui_components.labels.WrappingTextArea;
import utility.custom_ui_components.image.MakeRoundedProfile;
import utility.theme.colors.LabelColors;
import dao.base.DeleteDAO;
import dao.fetch.FetchFormValues;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import data.session.GlobalSession;
import data.model.Statement;
import data.session.StatementSession;
import java.awt.Dimension;
import utility.others.FormOpener;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;

public class StatementCard extends CustomBackground {

    private final Integer statementId;

    private final String photoName;
    private final String fullName;

    private final String statement;
    private final String complaintTopic;
    private final String complaintType;

    // private final String complaintTopic;
    public StatementCard(Statement statement) {

        this.statementId = statement.getStatementId();
        this.fullName = statement.getFullName();
        this.photoName = statement.getPhoto();
        this.statement = statement.getStatement();
        this.complaintTopic = statement.getComplaintTopic();
        this.complaintType = statement.getComplaintType();
        initComponents();

        applyTheme();
    }

    private void applyTheme() {
        Color solidLabelColor = LabelColors.SOLID_LABEL_COLOR;
        Color primaryLabelColor = LabelColors.PRIMARY_LABEL_COLOR;
        Color secondaryLabelColor = LabelColors.SECONDARY_LABEL_COLOR;

        witnessDetailsPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.BORDER_COLOR));

        UserInterfaceHelper.applyBoldLabel(fullNameLabel, fullName, 20, solidLabelColor);
        UserInterfaceHelper.applyBoldLabel(complaintDetailsLabel, "Complaint Details", 18, solidLabelColor);

        Icon complainantPhoto = new MakeRoundedProfile(photoName, 45, 45);
        photoLabel.setIcon(complainantPhoto);

        UserInterfaceHelper.applyBoldLabel(witnessLabel, "Witness", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(fullNameLabel, fullName, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(topicLabel, "Topic:", "topic", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(topicValueLabel, complaintTopic, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(complaintTypeLabel, "Type:", "type", 15, secondaryLabelColor);
        UserInterfaceHelper.applyBoldLabel(complaintTypeValueLabel, complaintType, 15, primaryLabelColor);

        UserInterfaceHelper.applyLabelWithIcon(statementLabel, "Stataement:", "description", 15, secondaryLabelColor);
        UserInterfaceHelper.applyWrappingTextArea(statementValueLabel, statement, 15, primaryLabelColor);

        if (GlobalSession.role.equalsIgnoreCase("Admin")) {
            editButton.setVisible(false);
            deleteButton.setVisible(false);
        }
        if (GlobalSession.isViewingComplaints){
            editButton.setVisible(false);
            deleteButton.setVisible(false);
            
            witnessDetailsPanel.setBorder(null);
            complaintDetilsPanel.setVisible(false);
        }
    }

    // Edit Button Action
    private void editStatement() {
        Statement statement = FetchFormValues.getStatementById(statementId);

        if (statement != null) {
            StatementSession.statementId = statement.getStatementId();
            StatementSession.personId = statement.getPersonId();
            StatementSession.fullName = statement.getFullName();
            StatementSession.photo = statement.getPhoto();
            StatementSession.complaintId = statement.getComplaintId();
            StatementSession.complaintTopic = statement.getComplaintTopic();
            StatementSession.statement = statement.getStatement();

            GlobalSession.statementPage = DisplayCardPanel.getCurrentPage();
            FormOpener.openStatementForm("Edit");
        } else {
            Helper.showError("Statement not found for ID: " + statementId);
        }
    }

    // Delete Button Action
    private void deleteStatement() {
        boolean confirmDeletion = Helper.showConfirmation("Are you sure you want to delete this statement?");
        if (confirmDeletion) {
            boolean deleted = DeleteDAO.deleteStatement(statementId);
            if (deleted) {
                GlobalSession.statementPage = DisplayCardPanel.getCurrentPage();
                ViewPanel.initDisplayCardPanel();
                Helper.showSuccess("Statement deleted successfully!");
            } else {
                Helper.showError("Failed to delete statement.");
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        witnessDetailsPanel = new javax.swing.JPanel();
        photoLabel = new javax.swing.JLabel();
        fullNameLabel = new BoldLabel();
        witnessLabel = new BoldLabel();
        editButton = new EditButton();
        deleteButton = new DeleteButton();
        statementValueLabel = new WrappingTextArea();
        statementLabel = new LabelWithIcon();
        complaintDetilsPanel = new javax.swing.JPanel();
        topicLabel = new LabelWithIcon();
        topicValueLabel = new BoldLabel();
        complaintTypeLabel = new LabelWithIcon();
        complaintTypeValueLabel = new BoldLabel();
        complaintDetailsLabel = new BoldLabel();

        witnessDetailsPanel.setOpaque(false);

        photoLabel.setPreferredSize(new java.awt.Dimension(45, 45));

        fullNameLabel.setPreferredSize(new java.awt.Dimension(260, 26));

        witnessLabel.setPreferredSize(new java.awt.Dimension(0, 15));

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

        statementLabel.setText(null);

        javax.swing.GroupLayout witnessDetailsPanelLayout = new javax.swing.GroupLayout(witnessDetailsPanel);
        witnessDetailsPanel.setLayout(witnessDetailsPanelLayout);
        witnessDetailsPanelLayout.setHorizontalGroup(
            witnessDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, witnessDetailsPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(witnessDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(witnessDetailsPanelLayout.createSequentialGroup()
                        .addComponent(photoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(witnessDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(witnessLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(fullNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, witnessDetailsPanelLayout.createSequentialGroup()
                        .addComponent(statementLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(witnessDetailsPanelLayout.createSequentialGroup()
                        .addGap(0, 20, Short.MAX_VALUE)
                        .addComponent(statementValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30))
        );
        witnessDetailsPanelLayout.setVerticalGroup(
            witnessDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, witnessDetailsPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(witnessDetailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(editButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(photoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(witnessDetailsPanelLayout.createSequentialGroup()
                        .addComponent(witnessLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(fullNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(statementLabel)
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(statementValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        complaintDetilsPanel.setOpaque(false);

        topicLabel.setPreferredSize(new java.awt.Dimension(0, 20));

        topicValueLabel.setPreferredSize(new java.awt.Dimension(0, 20));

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
                            .addComponent(topicLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(complaintDetilsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(topicValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
                    .addComponent(topicLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(topicValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            .addComponent(witnessDetailsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(complaintDetilsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(witnessDetailsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(complaintDetilsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
        deleteStatement();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
        editStatement();
    }//GEN-LAST:event_editButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel complaintDetailsLabel;
    private javax.swing.JPanel complaintDetilsPanel;
    private javax.swing.JLabel complaintTypeLabel;
    private javax.swing.JLabel complaintTypeValueLabel;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton editButton;
    private javax.swing.JLabel fullNameLabel;
    private javax.swing.JLabel photoLabel;
    private javax.swing.JLabel statementLabel;
    private javax.swing.JLabel statementValueLabel;
    private javax.swing.JLabel topicLabel;
    private javax.swing.JLabel topicValueLabel;
    private javax.swing.JPanel witnessDetailsPanel;
    private javax.swing.JLabel witnessLabel;
    // End of variables declaration//GEN-END:variables
}
