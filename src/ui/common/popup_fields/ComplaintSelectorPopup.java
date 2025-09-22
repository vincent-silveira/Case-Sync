package ui.common.popup_fields;

import ca.odell.glazedlists.EventList;
import ca.odell.glazedlists.GlazedLists;
import ca.odell.glazedlists.swing.AutoCompleteSupport;
import utility.custom_ui_components.background.BlurBackground;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.ClearButton;
import utility.custom_ui_components.buttons.CloseButton;
import utility.custom_ui_components.buttons.SaveButton;
import utility.custom_ui_components.fields.CustomComboBox;
import utility.custom_ui_components.labels.BoldLabel;
import java.util.List;
import javax.swing.BorderFactory;
import data.session.GlobalSession;
import dao.fetch.FetchIdValues;
import dao.fetch.FetchValuesForComboBox;
import dao.base.verify.EvidenceVerificationDAO;
import dao.base.verify.StatementVerificationDAO;
import dao.base.verify.SuspectVerificationDAO;
import dao.base.edit.EvidenceUpdateDAO;
import dao.base.edit.StatementUpdateDAO;
import dao.base.edit.SuspectUpdateDAO;
import javax.swing.SwingUtilities;
import data.session.EvidenceSession;
import data.session.StatementSession;
import data.session.SuspectSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class ComplaintSelectorPopup extends javax.swing.JDialog {

    private final String formType;
    private final String formName;

    private String complaintTopic;
    private Integer complaintId;

    public ComplaintSelectorPopup(java.awt.Frame parent, boolean modal, String formName, String formType) {
        super(parent, modal);
        this.formName = formName;
        this.formType = formType;

        setUndecorated(true);
        SwingUtilities.invokeLater(() -> {
            UserInterfaceHelper.setFullScreen(this);
        });

        initComponents();
        applyTheme();
        loadComboBoxValues();
        putValues();
    }

    // function to apply colors and set values for labels
    private void applyTheme() {
        this.setBackground(ThemeManager.TRANSPARENT_BG);
        UserInterfaceHelper.applyBackgroundForFromFields((CustomBackground) form, background);
        dataCB.requestFocusInWindow();
        // title
        titleBackground.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.INNER_DIALOG_BORDER));
        UserInterfaceHelper.applyBoldLabel(titleLabel, formType + " " + "Complaint Topic", 24, LabelColors.SOLID_LABEL_COLOR);
    }

    // function to load combo box values
    private void loadComboBoxValues() {
        List<String> complaintTopicList = FetchValuesForComboBox.getComplaintTopicList(GlobalSession.stationId);
        EventList<String> glazedStationNameList = GlazedLists.eventList(complaintTopicList);
        AutoCompleteSupport.install(dataCB, glazedStationNameList);
    }

    // function to set value of dat
    private void setDataValue() {
        switch (formName.toLowerCase()) {
            case "suspect" -> {
                complaintTopic = SuspectSession.complaintTopic;
                complaintId = SuspectSession.complaintId;
            }
            case "statement" -> {
                complaintTopic = StatementSession.complaintTopic;
                complaintId = StatementSession.complaintId;
            }
            case "evidence" -> {
                complaintTopic = EvidenceSession.complaintTopic;
                complaintId = EvidenceSession.complaintId;
            }
            default -> {
                break;
            }
        }
    }

    // function to put values
    private void putValues() {
        setDataValue();
        if (complaintTopic == null || complaintTopic.isEmpty()) {
            dataCB.setSelectedIndex(-1);
        } else {
            dataCB.setSelectedItem(complaintTopic);
        }
    }

    // function that checks values are not empty and are in proper format
    private boolean validateValues() {
        complaintTopic = (String) dataCB.getSelectedItem();
        return !(Helper.isNullOrEmpty(complaintTopic, "Select Complaint Topic"));
    }

    // function taht checks there are no duplicate values in database  
    private boolean verifyValues() {
        complaintId = FetchIdValues.getComplaintIdByTopic(GlobalSession.stationId, complaintTopic);

        if (complaintId == null) {
            Helper.showError("Complaint Topic is incorrect");
            clear();
            putValues();
            return false;
        }

        switch (formName.toLowerCase()) {
            case "suspect" -> {
                // Check if Suspect's person ID is null, if so skip the duplicate check
                if (SuspectSession.personId == null) {
                    return true;
                }
                // Check if the suspect already exists for this complaint
                if (SuspectVerificationDAO.isSuspectDuplicate(complaintId, SuspectSession.personId, SuspectSession.suspectId)) {
                    Helper.showError("This suspect already exists!");
                    clear();
                    return false;
                }
            }

            case "statement" -> {
                // Check if Statement's person ID or statement is null, if so skip the duplicate check
                if (StatementSession.personId == null || StatementSession.statement == null) {
                    return true;
                }
                // Check if the statement already exists for this complaint 
                if (StatementVerificationDAO.isStatementDuplicate(complaintId, StatementSession.personId, StatementSession.statement, StatementSession.statementId)) {
                    Helper.showError("This statement already exists!");
                    clear();
                    return false;
                }
            }

            case "evidence" -> {
                // Check if Evidence's title, type, or storage location is null, if so skip the duplicate check
                if (EvidenceSession.title == null || EvidenceSession.type == null || EvidenceSession.storageLocation == null) {
                    return true;
                }
                // Check if the evidence already exists for this complaint 
                if (EvidenceVerificationDAO.isEvidenceDuplicate(complaintId, EvidenceSession.title, EvidenceSession.type, EvidenceSession.storageLocation, EvidenceSession.evidenceId)) {
                    Helper.showError("This evidence already exists!");
                    clear();
                    return false;
                }
            }

            default -> {
                return true;
            }
        }

        return true;
    }

    // function that save data to the session
    private void saveSessionData() {
        switch (formName.toLowerCase()) {
            case "suspect" -> {
                SuspectSession.complaintTopic = complaintTopic;
                SuspectSession.complaintId = complaintId;
            }
            case "statement" -> {
                StatementSession.complaintTopic = complaintTopic;
                StatementSession.complaintId = complaintId;
            }
            case "evidence" -> {
                EvidenceSession.complaintTopic = complaintTopic;
                EvidenceSession.complaintId = complaintId;
            }
            default -> {
            }
        }
    }

    // Function for edit
    private boolean edit() {
        return switch (formName.toLowerCase()) {
            case "suspect" ->
                SuspectUpdateDAO.updateSuspectComplaintId(SuspectSession.suspectId, complaintId);
            case "statement" ->
                StatementUpdateDAO.updateStatementComplaint(StatementSession.statementId, complaintId);
            case "evidence" ->
                EvidenceUpdateDAO.updateEvidenceComplaint(EvidenceSession.evidenceId, complaintId);
            default ->
                false;
        };
    }

    // Save Button Action
    private void save() {
        if (!validateValues() || !verifyValues()) {
            return;
        }

        boolean isEdit = "Edit".equalsIgnoreCase(formType);
        if (isEdit && !edit()) {
            Helper.showError("Complaint Topic update failed.");
            return;
        }
        if (isEdit) {
            Helper.showSuccess("Complaint Topic updated successfully!");
        }
        saveSessionData();
        dispose();
    }

    // Clear Button Action
    private void clear() {
        dataCB.setSelectedIndex(-1);
    }

    // Close Button Action
    private void close() {
        clear();
        AnimatedFormHelper.fadeOutAndCloseDialog(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new BlurBackground();
        container = new javax.swing.JPanel();
        form = new CustomBackground();
        titleBackground = new javax.swing.JPanel();
        titleLabel = new BoldLabel();
        closeButton = new CloseButton();
        clearButton = new ClearButton();
        saveButton = new SaveButton();
        dataCB = new CustomComboBox<String>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        container.setOpaque(false);

        titleBackground.setOpaque(false);

        titleLabel.setPreferredSize(new java.awt.Dimension(0, 22));

        closeButton.setPreferredSize(new java.awt.Dimension(40, 35));
        closeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout titleBackgroundLayout = new javax.swing.GroupLayout(titleBackground);
        titleBackground.setLayout(titleBackgroundLayout);
        titleBackgroundLayout.setHorizontalGroup(
            titleBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(titleBackgroundLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0)
                .addComponent(closeButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        titleBackgroundLayout.setVerticalGroup(
            titleBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(titleBackgroundLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(titleBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(closeButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(26, 26, 26))
        );

        clearButton.setPreferredSize(new java.awt.Dimension(100, 40));
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });

        saveButton.setPreferredSize(new java.awt.Dimension(100, 40));
        saveButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveButtonActionPerformed(evt);
            }
        });

        dataCB.setEditable(true);
        dataCB.setPreferredSize(new java.awt.Dimension(450, 40));

        javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(form);
        form.setLayout(formLayout);
        formLayout.setHorizontalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(titleBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(formLayout.createSequentialGroup()
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(formLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(formLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(dataCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30))
        );
        formLayout.setVerticalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(titleBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(dataCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout containerLayout = new javax.swing.GroupLayout(container);
        container.setLayout(containerLayout);
        containerLayout.setHorizontalGroup(
            containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, containerLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(form, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        containerLayout.setVerticalGroup(
            containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(containerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(form, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(container, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(container, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(background, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void closeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeButtonActionPerformed
        close();
    }//GEN-LAST:event_closeButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        clear();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void saveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveButtonActionPerformed
        save();
    }//GEN-LAST:event_saveButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton closeButton;
    private javax.swing.JPanel container;
    private javax.swing.JComboBox<String> dataCB;
    private javax.swing.JPanel form;
    private javax.swing.JButton saveButton;
    private javax.swing.JPanel titleBackground;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
