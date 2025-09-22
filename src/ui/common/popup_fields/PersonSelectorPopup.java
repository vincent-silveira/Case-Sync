package ui.common.popup_fields;

import ca.odell.glazedlists.EventList;
import ca.odell.glazedlists.GlazedLists;
import ca.odell.glazedlists.matchers.TextMatcherEditor;
import ca.odell.glazedlists.swing.AutoCompleteSupport;
import utility.custom_ui_components.background.BlurBackground;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.ClearButton;
import utility.custom_ui_components.buttons.CloseButton;
import utility.custom_ui_components.buttons.SaveButton;
import utility.custom_ui_components.fields.CustomComboBox;
import utility.custom_ui_components.labels.BoldLabel;
import dao.fetch.FetchValuesForComboBox;
import dao.base.verify.OfficerVerificationDAO;
import dao.base.edit.ComplaintUpdateDAO;
import dao.fetch.FetchIndividualValues;
import dao.base.verify.ComplaintVerificationDAO;
import dao.base.verify.StatementVerificationDAO;
import dao.base.verify.SuspectVerificationDAO;
import dao.base.edit.OfficerUpdateDAO;
import dao.base.edit.StatementUpdateDAO;
import dao.base.edit.SuspectUpdateDAO;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import data.session.ComplaintSession;
import data.session.OfficerSession;
import data.session.StatementSession;
import data.session.SuspectSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class PersonSelectorPopup extends javax.swing.JDialog {

    private final String fieldName;
    private final String formType;

    private String fullName = null;
    private String personId = null;

    private boolean isSettingValues = false;

    private AutoCompleteSupport<String> personIdAutoComplete;

    public PersonSelectorPopup(java.awt.Frame parent, boolean modal, String fieldName, String formType) {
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
        addActionListner();
        putValues();

    }

    // function to apply colors and set values for labels
    private void applyTheme() {
        this.setBackground(ThemeManager.TRANSPARENT_BG);
        UserInterfaceHelper.applyBackgroundForFromFields((CustomBackground) form, background);
        fullNameCB.requestFocus();
        
        
        
        // Set title background border
        titleBackground.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.BORDER_COLOR));
        UserInterfaceHelper.applyBoldLabel(titleLabel, formType + " " + fieldName, 24, LabelColors.SOLID_LABEL_COLOR);

        // Label
        UserInterfaceHelper.applyBoldLabel(fullNameLabel, "Full Name", 16, LabelColors.PRIMARY_LABEL_COLOR);
        UserInterfaceHelper.applyBoldLabel(personIdLabel, "Person Id", 16, LabelColors.PRIMARY_LABEL_COLOR);
    }

    // function to load combo box values
    private void loadComboBoxValues() {
        List<String> nameList = switch (fieldName.toLowerCase()) {
            case "officer name" ->
                FetchValuesForComboBox.fetchNonOfficerFullNameList();
            case "complainant name", "suspect name", "witness name" ->
                FetchValuesForComboBox.fetchAllPersonFullNameList();
            default ->
                new ArrayList<>();
        };
        EventList<String> glazedNameList = GlazedLists.eventList(nameList);
        AutoCompleteSupport.install(fullNameCB, glazedNameList);
    }

    // function to load person id in combo box
    private void loadPersonIdComboBoxValues() {
        if (fullName == null || fullName.trim().isEmpty()) {
            // clear person ID combo box
            if (personIdAutoComplete != null) {
                personIdAutoComplete.getItemList().clear();
            }
            return;
        }
        if (fullName.length() <= 2) {
            return;
        }

        // loads the person id
        List<String> personalIdList = FetchValuesForComboBox.fetchPersonIdsByFullNameList(fullName);

        // checks if person id list is empty 
        if (personalIdList == null || personalIdList.isEmpty()) {
            Helper.showWarning("Invalid person name!");
            clear();
            JTextField editor = (JTextField) fullNameCB.getEditor().getEditorComponent();
            editor.setText("");
            putValues();
            if (personIdAutoComplete != null) {
                personIdAutoComplete.getItemList().clear();
            }
            return;
        }

        if (personIdAutoComplete == null) {
            EventList<String> idList = GlazedLists.eventList(personalIdList);
            personIdAutoComplete = AutoCompleteSupport.install(personIdCB, idList);
            personIdAutoComplete.setFilterMode(TextMatcherEditor.STARTS_WITH);
        } else {
            personIdAutoComplete.getItemList().clear();
            personIdAutoComplete.getItemList().addAll(personalIdList);
        }

        if (personalIdList.size() == 1) {
            personIdCB.setSelectedItem(personalIdList.getFirst());
        } else {
            personIdCB.setSelectedIndex(-1);
        }

    }

    // function to set value of data
    private void setDataValue() {
        // Set data values based on the fieldName
        switch (fieldName.toLowerCase()) {
            case "officer name" -> {
                fullName = OfficerSession.fullName;
                personId = OfficerSession.personId;
            }
            case "complainant name" -> {
                fullName = ComplaintSession.fullName;
                personId = ComplaintSession.complainantId;
            }
            case "suspect name" -> {
                fullName = SuspectSession.fullName;
                personId = SuspectSession.personId;
            }
            case "witness name" -> {
                fullName = StatementSession.fullName;
                personId = StatementSession.personId;
            }
            default -> {
            }
        }
    }

    // function to put values
    private void putValues() {
        isSettingValues = true;
        setDataValue();

        if (fullName == null || fullName.isEmpty()) {
            fullNameCB.setSelectedIndex(-1);
        } else {
            fullNameCB.setSelectedItem(fullName);
        }

        if (personId == null || personId.isEmpty()) {
            personIdCB.setSelectedIndex(-1);
        } else {
            personIdCB.setSelectedItem(personId);
        }
        isSettingValues = false;
    }

    // function that checks values are not empty and are in proper format
    private boolean validateValues() {
        fullName = (String) fullNameCB.getSelectedItem();
        personId = (String) personIdCB.getSelectedItem();

        return !(Helper.isNullOrEmpty(fullName, "Select Person") || Helper.isNullOrEmpty(personId, "Select Person Id"));
    }

    // function that checks there are no duplicate values in database  
    private boolean verifyValues() {
        switch (fieldName.toLowerCase()) {
            case "officer name" -> {
                if (OfficerVerificationDAO.isOfficerExistsByPersonId(personId, OfficerSession.officerId)) {
                    Helper.showError("This person is already an officer!");
                    putValues();
                    return false;
                }
            }
            case "complainant name" -> {
                if (ComplaintSession.type != null && ComplaintSession.description != null
                    && ComplaintVerificationDAO.isComplaintDuplicate(personId, ComplaintSession.type, ComplaintSession.description, ComplaintSession.complaintId)) {
                    Helper.showError("This complaint already exists!");
                    putValues();
                    return false;
                }
            }
            case "suspect name" -> {
                if (SuspectSession.complaintId != null && SuspectVerificationDAO.isSuspectDuplicate(SuspectSession.complaintId, personId, SuspectSession.suspectId)) {
                    Helper.showError("This suspect already exists!");
                    putValues();
                    return false;
                }
            }
            case "witness name" -> {
                if (StatementSession.complaintId != null && StatementSession.statement != null
                    && StatementVerificationDAO.isStatementDuplicate(StatementSession.complaintId, personId, StatementSession.statement, StatementSession.statementId)) {
                    Helper.showError("This statement already exists!");
                    putValues();
                    return false;
                }
            }
        }
        return true;
    }

    // function that save data to the session
    private void saveSessionData() {
        String photo = FetchIndividualValues.getPhotoByPersonId(personId);

        switch (fieldName.toLowerCase()) {
            case "officer name" -> {
                OfficerSession.fullName = fullName;
                OfficerSession.personId = personId;
                OfficerSession.photo = photo;
            }
            case "complainant name" -> {
                ComplaintSession.fullName = fullName;
                ComplaintSession.complainantId = personId;
                ComplaintSession.photo = photo;
            }
            case "suspect name" -> {
                SuspectSession.fullName = fullName;
                SuspectSession.personId = personId;
                SuspectSession.photo = photo;
            }
            case "witness name" -> {
                StatementSession.fullName = fullName;
                StatementSession.personId = personId;
                StatementSession.photo = photo;
            }
        }
    }

    // function for edit
    private boolean edit() {
        return switch (fieldName.toLowerCase()) {
            case "officer name" ->
                OfficerUpdateDAO.updateOfficersNameAndPersonId(OfficerSession.officerId, personId);
            case "complainant name" ->
                ComplaintUpdateDAO.updateComplainantPersonId(ComplaintSession.complaintId, personId);
            case "suspect name" ->
                SuspectUpdateDAO.updateSuspectPersonId(SuspectSession.suspectId, personId);
            case "witness name" ->
                StatementUpdateDAO.updateStatementPerson(StatementSession.statementId, personId);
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
        fullNameCB.setSelectedIndex(-1);
        fullName = null;
        personId = null;
        if (personIdAutoComplete != null) {
            personIdCB.setSelectedIndex(-1);
            personIdAutoComplete.getItemList().clear();

        }
    }

    // Close Button Action
    private void close() {
        clear();
        AnimatedFormHelper.fadeOutAndCloseDialog(this);
    }

    // Action Listner
    private void addActionListner() {
        // For selecting item normally
        fullNameCB.addActionListener((ActionEvent e) -> {
            if (isSettingValues) {
                return; // don't run during putValues()
            }
            fullName = (String) fullNameCB.getSelectedItem();
            if (fullName != null && !fullName.isBlank() && fullName.length() >= 3) {
                loadPersonIdComboBoxValues();
            }
        });

        // For typing in the combo box editor
        Component editorComponent = fullNameCB.getEditor().getEditorComponent();
        if (editorComponent instanceof JTextField textField) {
            textField.addKeyListener(new KeyAdapter() {
                @Override
                public void keyReleased(KeyEvent e) {
                    if (isSettingValues) {
                        return;
                    }
                    fullName = textField.getText();
                    if (fullName != null && !fullName.isBlank() && fullName.length() >= 3) {
                        loadPersonIdComboBoxValues();
                    }
                }
            });

        }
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
        fullNameLabel = new BoldLabel();
        fullNameCB = new CustomComboBox<String>();
        personIdLabel = new BoldLabel();
        personIdCB = new CustomComboBox<String>();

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

        fullNameCB.setEditable(true);
        fullNameCB.setPreferredSize(new java.awt.Dimension(450, 40));

        personIdCB.setEditable(true);
        personIdCB.setPreferredSize(new java.awt.Dimension(450, 40));

        javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(form);
        form.setLayout(formLayout);
        formLayout.setHorizontalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(titleBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(formLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(personIdLabel)
                    .addComponent(fullNameCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(formLayout.createSequentialGroup()
                            .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(personIdCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(fullNameLabel))
                .addGap(30, 30, 30))
        );
        formLayout.setVerticalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(titleBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(fullNameLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fullNameCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(personIdLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(personIdCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            .addGroup(backgroundLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(form, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(form, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
    private javax.swing.JPanel form;
    private javax.swing.JComboBox<String> fullNameCB;
    private javax.swing.JLabel fullNameLabel;
    private javax.swing.JComboBox<String> personIdCB;
    private javax.swing.JLabel personIdLabel;
    private javax.swing.JButton saveButton;
    private javax.swing.JPanel titleBackground;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
