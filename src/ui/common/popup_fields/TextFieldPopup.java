package ui.common.popup_fields;

import utility.custom_ui_components.background.BlurBackground;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.ClearButton;
import utility.custom_ui_components.buttons.CloseButton;
import utility.custom_ui_components.buttons.SaveButton;
import utility.custom_ui_components.fields.CustomTextField;
import utility.custom_ui_components.labels.BoldLabel;
import dao.base.verify.ComplaintVerificationDAO;
import dao.base.verify.EvidenceVerificationDAO;
import dao.base.verify.OfficerVerificationDAO;
import dao.base.verify.StationVerificationDAO;
import dao.base.edit.ComplaintUpdateDAO;
import dao.base.edit.EvidenceUpdateDAO;
import dao.base.edit.OfficerUpdateDAO;
import dao.base.edit.StationUpdateDAO;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import data.session.ComplaintSession;
import data.session.EvidenceSession;
import data.session.GlobalSession;
import data.session.OfficerSession;
import data.session.StationSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class TextFieldPopup extends javax.swing.JDialog {

    private final String fieldName;
    private final String formType;
    private String data;

    public TextFieldPopup(java.awt.Frame parent, boolean modal, String fieldName, String formType) {

        super(parent, modal);

        this.fieldName = fieldName;
        this.formType = formType;

        setUndecorated(true);
        SwingUtilities.invokeLater(() -> {
            UserInterfaceHelper.setFullScreen(TextFieldPopup.this);
        });

        initComponents();
        applyTheme();
        putValues();
    }

    // function to apply colors and set values for labels
    private void applyTheme() {

        this.setBackground(ThemeManager.TRANSPARENT_BG);
        UserInterfaceHelper.applyBackgroundForFromFields((CustomBackground) form, background);
        dataTF.requestFocusInWindow();

        // title
        titleBackground.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.INNER_DIALOG_BORDER));
        UserInterfaceHelper.applyBoldLabel(titleLabel, formType + " " + fieldName, 24, LabelColors.SOLID_LABEL_COLOR);
    }

    // function to set value of data
    private void setDataValue() {
        data = switch (fieldName.toLowerCase()) {
            case "badge number" ->
                OfficerSession.badgeNumber;
            case "station name" ->
                StationSession.stationName;
            case "phone" ->
                StationSession.phone;
            case "email" ->
                StationSession.email;
            case "topic" ->
                ComplaintSession.topic;
            case "title" ->
                EvidenceSession.title;
            default ->
                null;
        };
    }

    // function to put values
    private void putValues() {
        setDataValue();
        dataTF.setText(data == null || data.isEmpty() ? "" : data);
    }

    // function that checks values are not empty and are in proper format
    private boolean validateValues() {
        data = dataTF.getText();

        // check data is not empty
        if (Helper.isNullOrEmpty(data, "Enter " + fieldName)) {
            return false;
        }

        // Validate phone number
        if (fieldName.equalsIgnoreCase("Phone") && (!data.matches("\\d{10}"))) {
            Helper.showError("Phone number must be exactly 10 digits and contain only digits");
            return false;
        }

        // Validate email
        if (fieldName.equalsIgnoreCase("Email") && !data.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            Helper.showError("Enter a valid email address");
            return false;
        }

        return true;
    }

    // function taht checks there are no duplicate values in database  
    private boolean verifyValues() {
        switch (fieldName.toLowerCase()) {
            case "badge number" -> {
                if (OfficerVerificationDAO.isOfficerExistsByBadgeNumber(data, OfficerSession.officerId)) {
                    Helper.showError("This badge number is already assigned to another officer!");
                    putValues();
                    return false;
                }
            }
            case "station name" -> {
                // Check if city is entered
                if (StationSession.city == null || StationSession.city.isEmpty() || StationSession.city.equalsIgnoreCase("")) {
                    return true;
                }
                // Check if station with the same name and region exists in the database
                if (StationVerificationDAO.isStationExistsInSameDistrict(data, StationSession.city, StationSession.stationId)) {
                    Helper.showError("Station with the same name already exists in the selected city.");
                    putValues();
                    return false;
                }
            }
            case "phone" -> {
                // Check if phone number is used in another station
                if (StationVerificationDAO.isPhoneUsedInOtherStations(data, StationSession.stationId)) {
                    Helper.showError("Phone is already used by another station!");
                    putValues();
                    return false;
                }
                // Check if phone number is used in another person
                if (StationVerificationDAO.isPhoneUsedAsPersonsPhone(data)) {
                    Helper.showError("Phone is already used by another person!");
                    putValues();
                    return false;
                }
            }
            case "email" -> {
                // Check if email is used in another station
                if (StationVerificationDAO.isEmailUsedInOtherStations(data, StationSession.stationId)) {
                    Helper.showError("Email is already used by another station!");
                    putValues();
                    return false;
                }
                // Check if email is used in another person
                if (StationVerificationDAO.isEmailUsedAsPersonsEmail(data)) {
                    Helper.showError("Email is already used by another person!");
                    putValues();
                    return false;
                }
            }
            case "topic" -> {
                // Check if complaint exists
                if (ComplaintVerificationDAO.isComplaintTopicDuplicateForStation(GlobalSession.stationId, data, ComplaintSession.complaintId)) {
                    Helper.showError("Complaint with this topic exists");
                    putValues();
                    return false;
                }
            }
            case "title" -> {
                // Check if other details are entered
                if (EvidenceSession.complaintId == null && EvidenceSession.type == null && EvidenceSession.storageLocation == null) {
                    return true;
                }
                // Check if evidence title is duplicate
                if (EvidenceVerificationDAO.isEvidenceDuplicate(EvidenceSession.complaintId, data, EvidenceSession.type, EvidenceSession.storageLocation, EvidenceSession.evidenceId)) {
                    Helper.showError("This complaint has already been registered with the same details!");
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
            case "badge number":
                OfficerSession.badgeNumber = data;
                break;
            case "station name":
                StationSession.stationName = data;
                break;
            case "phone":
                StationSession.phone = data;
                break;
            case "email":
                StationSession.email = data;
                break;
            case "topic":
                ComplaintSession.topic = data;
                break;
            case "title":
                EvidenceSession.title = data;
                break;
            default:

                break;
        }
    }

    // function for edit
    private boolean edit() {
        return switch (fieldName.toLowerCase()) {
            case "badge number" ->
                OfficerUpdateDAO.updateOfficersBadgeNumber(OfficerSession.officerId, data);
            case "station name" ->
                StationUpdateDAO.updateStationName(StationSession.stationId, data);
            case "phone" ->
                StationUpdateDAO.updateStationPhoneNumber(StationSession.stationId, data);
            case "email" ->
                StationUpdateDAO.updateStationEmail(StationSession.stationId, data);
            case "topic" ->
                ComplaintUpdateDAO.updateComplaintTopic(ComplaintSession.complaintId, data);
            case "title" ->
                EvidenceUpdateDAO.updateEvidenceTitle(EvidenceSession.evidenceId, data);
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
        dataTF.setText("");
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
        dataTF = new CustomTextField();
        clearButton = new ClearButton();
        saveButton = new SaveButton();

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

        dataTF.setMinimumSize(new java.awt.Dimension(350, 35));
        dataTF.setPreferredSize(new java.awt.Dimension(500, 40));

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

        javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(form);
        form.setLayout(formLayout);
        formLayout.setHorizontalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(titleBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(dataTF, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(formLayout.createSequentialGroup()
                        .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30))
        );
        formLayout.setVerticalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(titleBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(dataTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
    private javax.swing.JTextField dataTF;
    private javax.swing.JPanel form;
    private javax.swing.JButton saveButton;
    private javax.swing.JPanel titleBackground;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
