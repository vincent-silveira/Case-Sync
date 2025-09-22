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
import dao.base.verify.ComplaintVerificationDAO;
import dao.base.verify.EvidenceVerificationDAO;
import dao.base.edit.ComplaintUpdateDAO;
import dao.base.edit.EvidenceUpdateDAO;
import dao.base.edit.OfficerUpdateDAO;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import data.session.ComplaintSession;
import data.session.EvidenceSession;
import data.session.OfficerSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class ComboBoxPopup extends javax.swing.JDialog {

    private final String fieldName;
    private final String formType;

    private List<String> dataList;
    private String data;

    public ComboBoxPopup(java.awt.Frame parent, boolean modal, String fieldName, String formType) {
        super(parent, modal);
        this.fieldName = fieldName;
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
        UserInterfaceHelper.applyBoldLabel(titleLabel, formType + " " + fieldName, 24, LabelColors.SOLID_LABEL_COLOR);
    }

    // function to load combo box values
    private void loadComboBoxValues() {
        switch (fieldName.toLowerCase()) {
            case "officer rank" ->
                dataList = List.of(
                    "Director General of Police (DGP)",
                    "Additional Director General of Police (ADGP)",
                    "Inspector General of Police (IGP)",
                    "Deputy Inspector General of Police (DIG)",
                    "Superintendent of Police (SP)",
                    "Additional Superintendent of Police (Addl. SP)",
                    "Deputy Superintendent of Police (DSP)",
                    "Inspector",
                    "Sub-Inspector (SI)",
                    "Assistant Sub-Inspector (ASI)",
                    "Head Constable",
                    "Senior Constable",
                    "Police Constable"
                );
            case "complaint type" ->
                dataList = List.of(
                    "Theft",
                    "Robbery",
                    "Assault",
                    "Murder",
                    "Kidnapping",
                    "Cyber Crime",
                    "Harassment",
                    "Domestic Violence",
                    "Fraud",
                    "Missing Person",
                    "Drug Related",
                    "Vandalism",
                    "Traffic Violation",
                    "Noise Complaint",
                    "Bribery",
                    "Stalking",
                    "Child Abuse",
                    "Sexual Assault",
                    "Trespassing",
                    "Other"
                );
            case "evidence type" ->
                dataList = List.of(
                    "Document",
                    "Image",
                    "Video",
                    "Physical Object",
                    "Other"
                );
            case "evidence storage location" ->
                dataList = List.of(
                    "Evidence Locker",
                    "Forensic Lab",
                    "Storage Room",
                    "External Facility",
                    "Other"
                );
            default -> {
            }
        }
        EventList<String> glazedDataList = GlazedLists.eventList(dataList);
        AutoCompleteSupport.install(dataCB, glazedDataList);
    }

    // function to set value of data
    private void setDataValue() {
        // set data value 
        switch (fieldName.toLowerCase()) {
            case "officer rank" ->
                data = OfficerSession.rank;
            case "complaint type" ->
                data = ComplaintSession.type;
            case "evidence type" ->
                data = EvidenceSession.type;
            case "evidence storage location" ->
                data = EvidenceSession.storageLocation;
            default -> {
            }
        }
    }

    // function to put values
    private void putValues() {
        setDataValue();
        if (data == null || data.isEmpty()) {
            dataCB.setSelectedIndex(-1);
        } else {
            dataCB.setSelectedItem(data);
        }
    }

    // function that checks values are not empty and are in proper format
    private boolean validateValues() {
        data = (String) dataCB.getSelectedItem();
        // Check if data is not empty
        if (Helper.isNullOrEmpty(data, "Enter " + fieldName)) {
            return false;
        }
        // Check if data is in the list
        if (!dataList.contains(data)) {
            Helper.showError("Invalid " + fieldName + ", select a correct one!");
            putValues();
            return false;
        }
        return true;
    }

    // function taht checks there are no duplicate values in database  
    private boolean verifyValues() {
        switch (fieldName.toLowerCase()) {
            case "complaint type" -> {
                // Check if complainantId or description is null, return true if not ready for verification
                if (ComplaintSession.complainantId == null || ComplaintSession.description == null) {
                    return true;
                }
                // Check if complaint already exists for the given complainant and description
                if (ComplaintVerificationDAO.isComplaintDuplicate(ComplaintSession.complainantId, data, ComplaintSession.description, ComplaintSession.complaintId)) {
                    Helper.showError("This complaint already exists!");
                    putValues();
                    return false;
                }
            }
            case "evidence type" -> {
                // Check if evidence details (complaintId, title, storageLocation) are not null before verification
                if (EvidenceSession.complaintId == null || EvidenceSession.title == null || EvidenceSession.storageLocation == null) {
                    return true;
                }
                // Check if evidence already exists for the given title, type, and location
                if (EvidenceVerificationDAO.isEvidenceDuplicate(EvidenceSession.complaintId, EvidenceSession.title, data, EvidenceSession.storageLocation, EvidenceSession.evidenceId)) {
                    Helper.showError("This evidence already exists!");
                    putValues();
                    return false;
                }
            }
            case "evidence storage location" -> {
                // Check if evidence details (complaintId, title, type) are not null before verification
                if (EvidenceSession.complaintId == null || EvidenceSession.title == null || EvidenceSession.type == null) {
                    return true;
                }
                // Check if evidence already exists for the given title, type, and storage location
                if (EvidenceVerificationDAO.isEvidenceDuplicate(EvidenceSession.complaintId, EvidenceSession.title, EvidenceSession.type, data, EvidenceSession.evidenceId)) {
                    Helper.showError("This evidence already exists!");
                    putValues();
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
        switch (fieldName.toLowerCase()) {
            case "officer rank" ->
                OfficerSession.rank = data;
            case "complaint type" ->
                ComplaintSession.type = data;
            case "evidence type" ->
                EvidenceSession.type = data;
            case "evidence storage location" ->
                EvidenceSession.storageLocation = data;
        }
    }

    // function for edit
    private boolean edit() {
        return switch (fieldName.toLowerCase()) {
            case "officer rank" ->
                OfficerUpdateDAO.updateOfficersRank(OfficerSession.officerId, data);
            case "complaint type" ->
                ComplaintUpdateDAO.updateComplaintType(ComplaintSession.complaintId, data);
            case "evidence type" ->
                EvidenceUpdateDAO.updateEvidenceType(EvidenceSession.evidenceId, data);
            case "evidence storage location" ->
                EvidenceUpdateDAO.updateEvidenceStorageLocation(EvidenceSession.evidenceId, data);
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
            Helper.showError(fieldName + " update failed.");
            return;
        }
        if (isEdit) {
            Helper.showSuccess(fieldName + " updated successfully!");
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
        form = new CustomBackground();
        titleBackground = new javax.swing.JPanel();
        titleLabel = new BoldLabel();
        closeButton = new CloseButton();
        clearButton = new ClearButton();
        saveButton = new SaveButton();
        dataCB = new CustomComboBox<String>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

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

        dataCB.setPreferredSize(new java.awt.Dimension(500, 40));

        javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(form);
        form.setLayout(formLayout);
        formLayout.setHorizontalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(titleBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(formLayout.createSequentialGroup()
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formLayout.createSequentialGroup()
                        .addGap(312, 312, 312)
                        .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(formLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(dataCB, 0, 0, Short.MAX_VALUE)))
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

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(form, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(form, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
    private javax.swing.JComboBox<String> dataCB;
    private javax.swing.JPanel form;
    private javax.swing.JButton saveButton;
    private javax.swing.JPanel titleBackground;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
