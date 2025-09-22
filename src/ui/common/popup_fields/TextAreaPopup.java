package ui.common.popup_fields;

import utility.custom_ui_components.background.BlurBackground;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.ClearButton;
import utility.custom_ui_components.buttons.CloseButton;
import utility.custom_ui_components.buttons.SaveButton;
import utility.custom_ui_components.fields.CustomTextArea;
import utility.custom_ui_components.labels.BoldLabel;
import dao.base.verify.ComplaintVerificationDAO;
import dao.base.verify.StatementVerificationDAO;
import dao.base.edit.ComplaintUpdateDAO;
import dao.base.edit.EvidenceUpdateDAO;
import dao.base.edit.StatementUpdateDAO;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import data.session.ComplaintSession;
import data.session.EvidenceSession;
import data.session.StatementSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class TextAreaPopup extends javax.swing.JDialog {

    private final String fieldName;
    private final String formType;

    private String data;

    public TextAreaPopup(java.awt.Frame parent, boolean modal, String fieldName, String formType) {
        super(parent, modal);

        this.fieldName = fieldName;
        this.formType = formType;

        setUndecorated(true);
        SwingUtilities.invokeLater(() -> {
            UserInterfaceHelper.setFullScreen(this);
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
        // Set data value based on field name
        data = switch (fieldName.toLowerCase()) {
            case "complaint description" ->
                ComplaintSession.description;
            case "witness statement" ->
                StatementSession.statement;
            case "evidence description" ->
                EvidenceSession.description;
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
        return !Helper.isNullOrEmpty(data, "Enter " + fieldName);
    }

    // function taht checks there are no duplicate values in database  
    private boolean verifyValues() {
        switch (fieldName.toLowerCase()) {
            case "complaint description" -> {
                // Check if complainantId and type are available for verification
                if (ComplaintSession.complainantId == null || ComplaintSession.type == null) {
                    return true;
                }
                // If values are available, check if the complaint is a duplicate
                if (ComplaintVerificationDAO.isComplaintDuplicate(ComplaintSession.complainantId, ComplaintSession.type, data, ComplaintSession.complaintId)) {
                    Helper.showError("This complaint already exists!");
                    putValues();
                    return false;
                }
            }
            case "witness statement" -> {
                // Check if complaintId and personId are available for verification
                if (StatementSession.complaintId == null || StatementSession.personId == null) {
                    return true;
                }
                // If values are available, check if the statement is a duplicate
                if (StatementVerificationDAO.isStatementDuplicate(StatementSession.complaintId, StatementSession.personId, data, StatementSession.statementId)) {
                    Helper.showError("This statement already exists!");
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
            case "complaint description":
                ComplaintSession.description = data;
                break;
            case "witness statement":
                StatementSession.statement = data;
                break;
            case "evidence description":
                EvidenceSession.description = data;
                break;
            default:
                break;
        }
    }

    // function for edit
    private boolean edit() {
        return switch (fieldName.toLowerCase()) {
            case "complaint description" ->
                ComplaintUpdateDAO.updateComplaintDescription(ComplaintSession.complaintId, data);
            case "witness statement" ->
                StatementUpdateDAO.updateStatement(StatementSession.statementId, data);
            case "evidence description" ->
                EvidenceUpdateDAO.updateEvidenceDescription(EvidenceSession.evidenceId, data);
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
        clearButton = new ClearButton();
        saveButton = new SaveButton();
        dataTF = new CustomTextArea();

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

        dataTF.setPreferredSize(new java.awt.Dimension(500, 70));

        javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(form);
        form.setLayout(formLayout);
        formLayout.setHorizontalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(titleBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formLayout.createSequentialGroup()
                        .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(dataTF, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
    private javax.swing.JTextArea dataTF;
    private javax.swing.JPanel form;
    private javax.swing.JButton saveButton;
    private javax.swing.JPanel titleBackground;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
