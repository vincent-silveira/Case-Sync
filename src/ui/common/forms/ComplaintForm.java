package ui.common.forms;

import ui.common.popup_fields.TextAreaPopup;
import ui.common.popup_fields.ComboBoxPopup;
import ui.common.popup_fields.PersonSelectorPopup;
import ui.common.popup_fields.TextFieldPopup;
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
import data.model.Complaint;
import data.session.ComplaintSession;
import data.session.GlobalSession;
import data.session.SuspectSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.FieldActionHelper;
import utility.helper.Helper;
import utility.others.MouseUtil;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class ComplaintForm extends javax.swing.JFrame {

    private static String type;
    Icon icon;

    // Constructor
    public ComplaintForm(String type) {
        ComplaintForm.type = type;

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
        UserInterfaceHelper.applyBoldLabel((BoldLabel) formTitle, type +" Complaint", 32, solidLabel);

        // Complainant Photo
        icon = new MakeRoundedProfile(ComplaintSession.photo, 180, 180);
        photoLabel.setIcon(icon);

        // Labels
        UserInterfaceHelper.applyBoldLabel((BoldLabel) fullNameLabel, "Complainant Full Name", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) topicLabel, "Complaint Topic", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) typeLabel, "Complaint Type", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) descriptionLabel, "Complaint Description", 16, primaryLabel);

        // Text Field placeholders
        ((EffectTextField) fullNameText).setPlaceholder("Enter Full Name");
        ((EffectTextField) topicText).setPlaceholder("Enter Topic");
        ((EffectTextField) typeText).setPlaceholder("Enter Complaint Type");
        ((EffectTextArea) descriptionText).setPlaceholder("Enter Description");
    }

    // Complainant Full Name Label
    private void fullNameAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(fullNameText, new PersonSelectorPopup(this, true, "Complainant Name", type), this::updateAndCheckFullName);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(fullNameText, new PersonSelectorPopup(this, true, "Complainant Name", type), this::loadLabels);
        }
    }

    // Complaint Topic Label
    private void topicAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(topicText, new TextFieldPopup(this, true, "Topic", type), this::updateAndCheckTopic);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(topicText, new TextFieldPopup(this, true, "Topic", type), this::loadLabels);
        }
    }

    // Complaint Type Label
    private void complaintTypeAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(typeText, new ComboBoxPopup(this, true, "Complaint Type", type), this::updateAndCheckComplaintType);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(typeText, new ComboBoxPopup(this, true, "Complaint Type", type), this::loadLabels);
        }
    }

    // Complaint Description Label
    private void descriptionAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(descriptionText, new TextAreaPopup(this, true, "Complaint Description", type), this::updateAndCheckDescription);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(descriptionText, new TextAreaPopup(this, true, "Complaint Description", type), this::loadLabels);
        }
    }

    // function to load the text fields and images 
    private void loadLabels() {
        photoLabel.setIcon(new MakeRoundedProfile(ComplaintSession.photo, 180, 180));
        fullNameText.setText(ComplaintSession.fullName);
        topicText.setText(ComplaintSession.topic);
        typeText.setText(ComplaintSession.type);
        descriptionText.setText(ComplaintSession.description);
    }

    // Validates and updates Full Name field
    private boolean updateAndCheckFullName() {
        icon = new MakeRoundedProfile(ComplaintSession.photo, 180, 180);
        photoLabel.setIcon(icon);
        fullNameText.setText(ComplaintSession.fullName);

        boolean isValid = ComplaintSession.fullName != null && ComplaintSession.complainantId != null && fullNameText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, fullNameText);
        return isValid;
    }

    // Validates and updates Topic field
    private boolean updateAndCheckTopic() {
        topicText.setText(ComplaintSession.topic);

        boolean isValid = ComplaintSession.topic != null && topicText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, topicText);
        return isValid;
    }

    // Validates and updates Complaint Type field
    private boolean updateAndCheckComplaintType() {
        typeText.setText(ComplaintSession.type);

        boolean isValid = ComplaintSession.type != null && typeText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, typeText);
        return isValid;
    }

    // Validates and updates Description field
    private boolean updateAndCheckDescription() {
        descriptionText.setText(ComplaintSession.description);

        boolean isValid = ComplaintSession.description != null && descriptionText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, descriptionText);
        return isValid;
    }

    // Action Listners  
    private void initActionListners() {
        MouseUtil.addMouseActionToAll((evt) -> fullNameAction(), fullNameText, fullNameButton);
        MouseUtil.addMouseActionToAll((evt) -> topicAction(), topicText, topicButton);
        MouseUtil.addMouseActionToAll((evt) -> complaintTypeAction(), typeText, typeButton);
        MouseUtil.addMouseActionToAll((evt) -> descriptionAction(), descriptionText, descriptionButton);
    }

    // Check all fields are entered
    private boolean checkAllFieldsAreEntered() {
        boolean fullNameEntered = updateAndCheckFullName();
        boolean topicEntered = updateAndCheckTopic();
        boolean complaintTypeEntered = updateAndCheckComplaintType();
        boolean descriptionEntered = updateAndCheckDescription();
        return (fullNameEntered && topicEntered && complaintTypeEntered && descriptionEntered);
    }

    // Resets fields color effects
    private void resetFieldsEffects() {
        ((EffectTextField) fullNameText).resetEffect();
        ((EffectTextField) typeText).resetEffect();
        ((EffectTextField) topicText).resetEffect();
        ((EffectTextArea) descriptionText).resetEffect();

    }

    private void save() {
        // check all fields are entered
        if (!checkAllFieldsAreEntered()) {
            Helper.showError("Enter all the fields");
            return;
        }

        // store the data into object
        Complaint complaint = new Complaint();
        complaint.setComplainantId(ComplaintSession.complainantId);
        complaint.setTopic(ComplaintSession.topic);
        complaint.setType(ComplaintSession.type);
        complaint.setDescription(ComplaintSession.description);
        complaint.setRecordedBy(GlobalSession.officerId);
        complaint.setStationId(GlobalSession.stationId);

        System.out.println(complaint.toString());

        // store data in database
        boolean success = InsertDAO.insertComplaint(complaint);
        Helper.handleDatabaseOperation("Complaint", ComplaintSession.fullName, success, "registered", this::clear);

    }

    // Clear Button Function
    private void clear() {
        resetFieldsEffects();
        ComplaintSession.resetFormValues();
        icon = new MakeRoundedProfile(SuspectSession.photo, 180, 180);
        photoLabel.setIcon(icon);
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
        fullNamePanel = new javax.swing.JPanel();
        fullNameLabel = new BoldLabel();
        fullNameText = new EffectTextField();
        fullNameButton = new EditButton();
        formRightPanel = new javax.swing.JPanel();
        topicPanel = new javax.swing.JPanel();
        topicLabel = new BoldLabel();
        topicText = new EffectTextField();
        topicButton = new EditButton();
        typePanel = new javax.swing.JPanel();
        typeLabel = new BoldLabel();
        typeText = new EffectTextField();
        typeButton = new EditButton();
        descriptionPanel = new javax.swing.JPanel();
        descriptionLabel = new BoldLabel();
        descriptionButton = new EditButton();
        descriptionText = new EffectTextArea();
        buttonPanel = new javax.swing.JPanel();
        saveButton = new SaveButton();
        clearButton = new ClearButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        background.setPreferredSize(new java.awt.Dimension(910, 550));

        formContainer.setPreferredSize(new java.awt.Dimension(910, 550));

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
                .addComponent(formTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
        formLeftPanel.setPreferredSize(new java.awt.Dimension(452, 384));

        photoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photoLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/assets/pictures/user-image.jpg"))); // NOI18N
        photoLabel.setAlignmentY(0.0F);
        photoLabel.setPreferredSize(new java.awt.Dimension(180, 180));

        fullNamePanel.setOpaque(false);

        fullNameText.setEditable(false);
        fullNameText.setPreferredSize(new java.awt.Dimension(320, 35));

        fullNameButton.setAlignmentY(0.0F);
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

        javax.swing.GroupLayout formLeftPanelLayout = new javax.swing.GroupLayout(formLeftPanel);
        formLeftPanel.setLayout(formLeftPanelLayout);
        formLeftPanelLayout.setHorizontalGroup(
            formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLeftPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(fullNamePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formLeftPanelLayout.createSequentialGroup()
                .addGap(136, 136, 136)
                .addComponent(photoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(136, 136, 136))
        );
        formLeftPanelLayout.setVerticalGroup(
            formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLeftPanelLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(photoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(fullNamePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );

        formRightPanel.setBackground(new java.awt.Color(255, 51, 51));
        formRightPanel.setOpaque(false);
        formRightPanel.setPreferredSize(new java.awt.Dimension(452, 384));

        topicPanel.setOpaque(false);

        topicText.setEditable(false);
        topicText.setPreferredSize(new java.awt.Dimension(320, 35));

        topicButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout topicPanelLayout = new javax.swing.GroupLayout(topicPanel);
        topicPanel.setLayout(topicPanelLayout);
        topicPanelLayout.setHorizontalGroup(
            topicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topicPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(topicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(topicPanelLayout.createSequentialGroup()
                        .addComponent(topicText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(topicButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(topicLabel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        topicPanelLayout.setVerticalGroup(
            topicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(topicPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(topicLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(topicPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(topicText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(topicButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        typePanel.setOpaque(false);

        typeText.setEditable(false);
        typeText.setPreferredSize(new java.awt.Dimension(320, 35));

        typeButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout typePanelLayout = new javax.swing.GroupLayout(typePanel);
        typePanel.setLayout(typePanelLayout);
        typePanelLayout.setHorizontalGroup(
            typePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(typePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(typePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(typeLabel)
                    .addComponent(typeText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(typeButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        typePanelLayout.setVerticalGroup(
            typePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(typePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(typeLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(typePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(typeButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(typeText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        descriptionPanel.setOpaque(false);

        descriptionButton.setPreferredSize(new java.awt.Dimension(40, 30));

        descriptionText.setColumns(20);
        descriptionText.setRows(5);

        javax.swing.GroupLayout descriptionPanelLayout = new javax.swing.GroupLayout(descriptionPanel);
        descriptionPanel.setLayout(descriptionPanelLayout);
        descriptionPanelLayout.setHorizontalGroup(
            descriptionPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(descriptionPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(descriptionPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(descriptionLabel)
                    .addComponent(descriptionText, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(descriptionButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        descriptionPanelLayout.setVerticalGroup(
            descriptionPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(descriptionPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(descriptionLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(descriptionPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(descriptionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(descriptionText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout formRightPanelLayout = new javax.swing.GroupLayout(formRightPanel);
        formRightPanel.setLayout(formRightPanelLayout);
        formRightPanelLayout.setHorizontalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(topicPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(typePanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(descriptionPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34))
        );
        formRightPanelLayout.setVerticalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(topicPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(typePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(descriptionPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13))
        );

        buttonPanel.setBackground(new java.awt.Color(255, 0, 51));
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
            .addGroup(formContainerLayout.createSequentialGroup()
                .addComponent(formLeftPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(formRightPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(formTitleBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(buttonPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 910, Short.MAX_VALUE)
        );
        formContainerLayout.setVerticalGroup(
            formContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formContainerLayout.createSequentialGroup()
                .addComponent(formTitleBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addGroup(formContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(formRightPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 377, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(formLeftPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 378, Short.MAX_VALUE))
                .addGap(0, 0, 0)
                .addComponent(buttonPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 910, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(backgroundLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(formContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 550, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(backgroundLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(formContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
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
    private javax.swing.JButton descriptionButton;
    private javax.swing.JLabel descriptionLabel;
    private javax.swing.JPanel descriptionPanel;
    private javax.swing.JTextArea descriptionText;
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
    private javax.swing.JButton topicButton;
    private javax.swing.JLabel topicLabel;
    private javax.swing.JPanel topicPanel;
    private javax.swing.JTextField topicText;
    private javax.swing.JButton typeButton;
    private javax.swing.JLabel typeLabel;
    private javax.swing.JPanel typePanel;
    private javax.swing.JTextField typeText;
    // End of variables declaration//GEN-END:variables
}
