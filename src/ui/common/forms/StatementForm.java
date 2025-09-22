package ui.common.forms;

import ui.common.popup_fields.TextAreaPopup;
import ui.common.popup_fields.ComplaintSelectorPopup;
import ui.common.popup_fields.PersonSelectorPopup;
import ui.views.ViewPanel;
import utility.custom_ui_components.background.BlurBackground;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.ClearButton;
import utility.custom_ui_components.buttons.CloseButton;
import utility.custom_ui_components.buttons.EditButton;
import utility.custom_ui_components.buttons.SaveButton;
import utility.custom_ui_components.fields.EffectTextArea;
import utility.custom_ui_components.fields.EffectTextField;
import utility.custom_ui_components.labels.BoldLabel;
import utility.custom_ui_components.image.MakeRoundedProfile;
import dao.base.InsertDAO;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.SwingUtilities;
import data.model.Statement;
import data.session.GlobalSession;
import data.session.StatementSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.FieldActionHelper;
import utility.helper.Helper;
import utility.others.MouseUtil;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class StatementForm extends javax.swing.JFrame {

    private static String type;
    Icon icon;

    // Constructor
    public StatementForm(String type) {
        StatementForm.type = type;

        setUndecorated(true);
        SwingUtilities.invokeLater(() -> {
            UserInterfaceHelper.setFullScreen(this);
        });

        initComponents();
        initActionListners();
        applyTheme();
        if (type.equalsIgnoreCase("Edit")) {
            loadLabels();
        }
    }

    // function to apply colors and set values for labels
    private void applyTheme() {
        // Get basic colors
        Color primaryLabel = LabelColors.PRIMARY_LABEL_COLOR;
        Color solidLabel = LabelColors.SOLID_LABEL_COLOR;

        UserInterfaceHelper.handleFormMode(type, buttonPanel, saveButton, clearButton);

        // Apply background and form settings
        this.setBackground(ThemeManager.TRANSPARENT_BG);
        UserInterfaceHelper.applyBackgroundForForms((CustomBackground) formContainer, background);

        // Title
        formTitleBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.FORM_BORDER));
        UserInterfaceHelper.applyBoldLabel((BoldLabel) formTitle, type +" Statement", 32, solidLabel);

        // Witness Photo
        icon = new MakeRoundedProfile(StatementSession.photo, 180, 180);
        photoLabel.setIcon(icon);

        // Labels
        UserInterfaceHelper.applyBoldLabel((BoldLabel) complaintTopicLabel, "Complaint Topic", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) fullNameLabel, "Witness Full Name", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) statementLabel, "Statement", 16, primaryLabel);

        // Text Field placeholders
        ((EffectTextField) complaintTopicText).setPlaceholder("Enter Topic");
        ((EffectTextField) fullNameText).setPlaceholder("Enter Witness Name");
        ((EffectTextArea) statementText).setPlaceholder("Enter Statement");
    }

    // Complaint Topic Label
    private void complaintTopicAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(complaintTopicText, new ComplaintSelectorPopup(this, true, "Statement", type), this::updateAndCheckComplaintTopic);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(complaintTopicText, new ComplaintSelectorPopup(this, true, "Statement", type), this::loadLabels);
        }
    }

    // Witness Name Label
    private void fullNameAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(fullNameText, new PersonSelectorPopup(this, true, "Witness Name", type), this::updateAndCheckFullName);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(fullNameText, new PersonSelectorPopup(this, true, "Witness Name", type), this::loadLabels);
        }
    }

    // Statement Label
    private void statementAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(statementText, new TextAreaPopup(this, true, "Witness Statement", type), this::updateAndCheckStatement);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(statementText, new TextAreaPopup(this, true, "Witness Statement", type), this::loadLabels);
        }
    }

    // function to load the text fields and images 
    private void loadLabels() {
        photoLabel.setIcon(new MakeRoundedProfile(StatementSession.photo, 180, 180));
        fullNameText.setText(StatementSession.fullName);
        complaintTopicText.setText(StatementSession.complaintTopic);
        statementText.setText(StatementSession.statement);
    }

    // Validates and updates Complaint Topic field
    private boolean updateAndCheckComplaintTopic() {
        complaintTopicText.setText(StatementSession.complaintTopic);
        boolean isValid = StatementSession.complaintId != null && StatementSession.complaintTopic != null && complaintTopicText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, complaintTopicText);
        return isValid;
    }

    // Validates and updates Full Name field
    private boolean updateAndCheckFullName() {
        icon = new MakeRoundedProfile(StatementSession.photo, 180, 180);
        fullNameText.setText(StatementSession.fullName);
        photoLabel.setIcon(icon);
        boolean isValid = StatementSession.fullName != null && StatementSession.personId != null && fullNameText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, fullNameText);
        return isValid;
    }

    // Validates and updates Statement field
    private boolean updateAndCheckStatement() {
        statementText.setText(StatementSession.statement);
        boolean isValid = StatementSession.statement != null && statementText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, statementText);
        return isValid;
    }

    // Action Listners 
    private void initActionListners() {
        MouseUtil.addMouseActionToAll((evt) -> complaintTopicAction(), complaintTopicText, complaintTopicButton);
        MouseUtil.addMouseActionToAll((evt) -> fullNameAction(), fullNameText, fullNameButton);
        MouseUtil.addMouseActionToAll((evt) -> statementAction(), statementText, statementButton);
    }

    // Check all fields are entered
    private boolean checkAllFieldsAreEntered() {
        boolean topicEnterd = updateAndCheckComplaintTopic();
        boolean fullNameEntered = updateAndCheckFullName();
        boolean statementEntered = updateAndCheckStatement();
        return (topicEnterd && fullNameEntered && statementEntered);
    }

    // Resets fields color effects
    private void resetFieldsEffects() {
        ((EffectTextField) complaintTopicText).resetEffect();
        ((EffectTextField) fullNameText).resetEffect();
        ((EffectTextArea) statementText).resetEffect();
    }

    // Save Button Function
    private void save() {
        // check all fields are entered
        if (!checkAllFieldsAreEntered()) {
            Helper.showError("Enter all the fields");
            return;
        }

        // store the data into object
        Statement statement = new Statement();
        statement.setComplaintId(StatementSession.complaintId);
        statement.setPersonId(StatementSession.personId);
        statement.setStatement(StatementSession.statement);
        statement.setRecordedBy(GlobalSession.officerId);

        // store data in database
        boolean success = InsertDAO.insertStatement(statement);
        Helper.handleDatabaseOperation("Statement", "Statement", success, "added", this::clear);

    }

    // Clear Button Function
    private void clear() {
        resetFieldsEffects();
        StatementSession.resetFormValues();
        icon = new MakeRoundedProfile(StatementSession.photo, 180, 180);
        System.out.println(StatementSession.photo);
    }

    // Close Button Function
    private void close() {
        if (!GlobalSession.currentPanelName.equalsIgnoreCase("Dashboard")) {
            ViewPanel.initDisplayCardPanel();
        }
        clear();
        AnimatedFormHelper.fadeOutAndCloseFrame(this);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new BlurBackground();
        formContainer = new CustomBackground();
        formTitleBar = new javax.swing.JPanel();
        formTitle = new BoldLabel();
        closeButton = new CloseButton();
        formLeftPanel = new javax.swing.JPanel();
        photoLabel = new javax.swing.JLabel();
        formRightPanel = new javax.swing.JPanel();
        complaintTopicPanel = new javax.swing.JPanel();
        complaintTopicLabel = new BoldLabel();
        complaintTopicText = new EffectTextField();
        complaintTopicButton = new EditButton();
        fullNamePanel = new javax.swing.JPanel();
        fullNameLabel = new BoldLabel();
        fullNameText = new EffectTextField();
        fullNameButton = new EditButton();
        statementPanel = new javax.swing.JPanel();
        statementLabel = new BoldLabel();
        statementButton = new EditButton();
        statementText = new EffectTextArea();
        buttonPanel = new javax.swing.JPanel();
        saveButton = new SaveButton();
        clearButton = new ClearButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        formContainer.setPreferredSize(new java.awt.Dimension(692, 560));

        formTitleBar.setOpaque(false);

        formTitle.setPreferredSize(new java.awt.Dimension(740, 32));

        closeButton.setPreferredSize(new java.awt.Dimension(40, 32));
        closeButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closeButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout formTitleBarLayout = new javax.swing.GroupLayout(formTitleBar);
        formTitleBar.setLayout(formTitleBarLayout);
        formTitleBarLayout.setHorizontalGroup(
            formTitleBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formTitleBarLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(formTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addGap(0, 0, 0)
                .addComponent(closeButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        formTitleBarLayout.setVerticalGroup(
            formTitleBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formTitleBarLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(formTitleBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(closeButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(formTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        formLeftPanel.setBackground(new java.awt.Color(0, 255, 255));
        formLeftPanel.setOpaque(false);
        formLeftPanel.setPreferredSize(new java.awt.Dimension(240, 354));

        photoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photoLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/pictures/user-image.jpg"))); // NOI18N
        photoLabel.setAlignmentY(0.0F);
        photoLabel.setPreferredSize(new java.awt.Dimension(180, 180));

        javax.swing.GroupLayout formLeftPanelLayout = new javax.swing.GroupLayout(formLeftPanel);
        formLeftPanel.setLayout(formLeftPanelLayout);
        formLeftPanelLayout.setHorizontalGroup(
            formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formLeftPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(photoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        formLeftPanelLayout.setVerticalGroup(
            formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLeftPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(photoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        formRightPanel.setBackground(new java.awt.Color(0, 255, 255));
        formRightPanel.setOpaque(false);
        formRightPanel.setPreferredSize(new java.awt.Dimension(452, 354));

        complaintTopicPanel.setOpaque(false);

        complaintTopicText.setEditable(false);
        complaintTopicText.setPreferredSize(new java.awt.Dimension(320, 35));

        complaintTopicButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout complaintTopicPanelLayout = new javax.swing.GroupLayout(complaintTopicPanel);
        complaintTopicPanel.setLayout(complaintTopicPanelLayout);
        complaintTopicPanelLayout.setHorizontalGroup(
            complaintTopicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(complaintTopicPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(complaintTopicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(complaintTopicLabel)
                    .addGroup(complaintTopicPanelLayout.createSequentialGroup()
                        .addComponent(complaintTopicText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(complaintTopicButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        complaintTopicPanelLayout.setVerticalGroup(
            complaintTopicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(complaintTopicPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(complaintTopicLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(complaintTopicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(complaintTopicPanelLayout.createSequentialGroup()
                        .addComponent(complaintTopicText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(complaintTopicButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        fullNamePanel.setOpaque(false);

        fullNameText.setEditable(false);
        fullNameText.setPreferredSize(new java.awt.Dimension(320, 35));

        fullNameButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout fullNamePanelLayout = new javax.swing.GroupLayout(fullNamePanel);
        fullNamePanel.setLayout(fullNamePanelLayout);
        fullNamePanelLayout.setHorizontalGroup(
            fullNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fullNamePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(fullNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(fullNameLabel)
                    .addGroup(fullNamePanelLayout.createSequentialGroup()
                        .addComponent(fullNameText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(fullNameButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        fullNamePanelLayout.setVerticalGroup(
            fullNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(fullNamePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(fullNameLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(fullNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(fullNamePanelLayout.createSequentialGroup()
                        .addComponent(fullNameText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(fullNameButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        statementPanel.setOpaque(false);

        statementButton.setPreferredSize(new java.awt.Dimension(40, 30));

        statementText.setColumns(20);
        statementText.setRows(5);

        javax.swing.GroupLayout statementPanelLayout = new javax.swing.GroupLayout(statementPanel);
        statementPanel.setLayout(statementPanelLayout);
        statementPanelLayout.setHorizontalGroup(
            statementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statementPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(statementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(statementLabel)
                    .addComponent(statementText, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(statementButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        statementPanelLayout.setVerticalGroup(
            statementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statementPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(statementLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(statementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(statementButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(statementText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout formRightPanelLayout = new javax.swing.GroupLayout(formRightPanel);
        formRightPanel.setLayout(formRightPanelLayout);
        formRightPanelLayout.setHorizontalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(statementPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(fullNamePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(complaintTopicPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34))
        );
        formRightPanelLayout.setVerticalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(complaintTopicPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(fullNamePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(statementPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        buttonPanel.setOpaque(false);
        buttonPanel.setPreferredSize(new java.awt.Dimension(800, 84));

        saveButton.setPreferredSize(new java.awt.Dimension(100, 40));
        saveButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveButtonActionPerformed(evt);
            }
        });

        clearButton.setPreferredSize(new java.awt.Dimension(100, 40));
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout buttonPanelLayout = new javax.swing.GroupLayout(buttonPanel);
        buttonPanel.setLayout(buttonPanelLayout);
        buttonPanelLayout.setHorizontalGroup(
            buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, buttonPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        buttonPanelLayout.setVerticalGroup(
            buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(buttonPanelLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40))
        );

        javax.swing.GroupLayout formContainerLayout = new javax.swing.GroupLayout(formContainer);
        formContainer.setLayout(formContainerLayout);
        formContainerLayout.setHorizontalGroup(
            formContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(buttonPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 692, Short.MAX_VALUE)
            .addComponent(formTitleBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formContainerLayout.createSequentialGroup()
                .addComponent(formLeftPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(formRightPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        formContainerLayout.setVerticalGroup(
            formContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formContainerLayout.createSequentialGroup()
                .addComponent(formTitleBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addGroup(formContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(formRightPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(formLeftPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, 0)
                .addComponent(buttonPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 979, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                    .addContainerGap(143, Short.MAX_VALUE)
                    .addComponent(formContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(144, Short.MAX_VALUE)))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 560, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(formContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        getContentPane().add(background, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void saveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveButtonActionPerformed
        save();
    }//GEN-LAST:event_saveButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        clear();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void closeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closeButtonActionPerformed
        close();
    }//GEN-LAST:event_closeButtonActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton closeButton;
    private javax.swing.JButton complaintTopicButton;
    private javax.swing.JLabel complaintTopicLabel;
    private javax.swing.JPanel complaintTopicPanel;
    private javax.swing.JTextField complaintTopicText;
    private javax.swing.JPanel formContainer;
    private javax.swing.JPanel formLeftPanel;
    private javax.swing.JPanel formRightPanel;
    private javax.swing.JLabel formTitle;
    private javax.swing.JPanel formTitleBar;
    private javax.swing.JButton fullNameButton;
    private javax.swing.JLabel fullNameLabel;
    private javax.swing.JPanel fullNamePanel;
    private javax.swing.JTextField fullNameText;
    private javax.swing.JLabel photoLabel;
    private javax.swing.JButton saveButton;
    private javax.swing.JButton statementButton;
    private javax.swing.JLabel statementLabel;
    private javax.swing.JPanel statementPanel;
    private javax.swing.JTextArea statementText;
    // End of variables declaration//GEN-END:variables
}
