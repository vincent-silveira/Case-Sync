package ui.common.forms;

import ui.common.popup_fields.TextAreaPopup;
import ui.common.popup_fields.ComboBoxPopup;
import ui.common.popup_fields.ComplaintSelectorPopup;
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
import utility.theme.colors.LabelColors;
import utility.helper.Helper;
import javax.swing.BorderFactory;
import dao.base.InsertDAO;
import java.awt.Color;
import javax.swing.SwingUtilities;
import data.model.Evidence;
import data.session.EvidenceSession;
import data.session.GlobalSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.FieldActionHelper;
import utility.others.MouseUtil;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;

public class EvidenceForm extends javax.swing.JFrame {

    private static String type;

    // Constructor
    public EvidenceForm(String type) {
        EvidenceForm.type = type;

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

    private void applyTheme() {
        // get basic colors
        Color primaryLabel = LabelColors.PRIMARY_LABEL_COLOR;
        Color solidLabel = LabelColors.SOLID_LABEL_COLOR;

        UserInterfaceHelper.handleFormMode(type, buttonPanel, saveButton, clearButton);

        // Apply background and form settings
        this.setBackground(ThemeManager.TRANSPARENT_BG);
        UserInterfaceHelper.applyBackgroundForForms((CustomBackground) formContainer, background);

        // Title
        formTitleBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.FORM_BORDER));
        UserInterfaceHelper.applyBoldLabel((BoldLabel) formTitle, type +" Evidence", 32, solidLabel);

        // Labels
        UserInterfaceHelper.applyBoldLabel((BoldLabel) complaintTopicLabel, "Complaint Topic", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) titleLabel, "Evidence Title", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) typeLabel, "Evidence Type", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) storageLocationLabel, "Storage Location", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) descriptionLabel, "Evidence Description", 16, primaryLabel);

        // Text Field placeholders
        ((EffectTextField) complaintTopicText).setPlaceholder("Enter Complaint Topic");
        ((EffectTextField) titleText).setPlaceholder("Enter Evidence Title");
        ((EffectTextField) typeText).setPlaceholder("Enter Evidence Type");
        ((EffectTextField) storageLocationText).setPlaceholder("Enter Storage Location");
        ((EffectTextArea) descriptionText).setPlaceholder("Enter Description");
    }

    // Complaint Topic Label
    private void complaintTopicAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(complaintTopicText, new ComplaintSelectorPopup(this, true, "Evidence", type), this::updateAndCheckComplaintTopic);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(complaintTopicText, new ComplaintSelectorPopup(this, true, "Evidence", type), this::loadLabels);
        }
    }

    // Evidence Title Label
    private void evidenceTitleAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(titleText, new TextFieldPopup(this, true, "Title", type), this::updateAndCheckEvidenceTitle);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(titleText, new TextFieldPopup(this, true, "Title", type), this::loadLabels);
        }
    }

    // Evidence Type Label
    private void evidenceTypeAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(typeText, new ComboBoxPopup(this, true, "Evidence Type", type), this::updateAndCheckEvidenceType);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(typeText, new ComboBoxPopup(this, true, "Evidence Type", type), this::loadLabels);
        }
    }

    // Storage Location Label
    private void storageLocationAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(storageLocationText, new ComboBoxPopup(this, true, "Evidence Storage Location", type), this::updateAndCheckStorageLocation);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(storageLocationText, new ComboBoxPopup(this, true, "Evidence Storage Location", type), this::loadLabels);
        }
    }

    // Evidence Description Label
    private void descriptionAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(descriptionText, new TextAreaPopup(this, true, "Evidence Description", type), this::updateAndCheckDescription);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(descriptionText, new TextAreaPopup(this, true, "Evidence Description", type), this::loadLabels);
        }
    }

    // function to load the text fields and images 
    private void loadLabels() {
        complaintTopicText.setText(EvidenceSession.complaintTopic);
        titleText.setText(EvidenceSession.title);
        typeText.setText(EvidenceSession.type);
        storageLocationText.setText(EvidenceSession.storageLocation);
        descriptionText.setText(EvidenceSession.description);
    }

    // Validates and updates Complaint Topic field
    private boolean updateAndCheckComplaintTopic() {
        complaintTopicText.setText(EvidenceSession.complaintTopic);
        boolean isValid = EvidenceSession.complaintTopic != null && EvidenceSession.complaintId != null && complaintTopicText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, complaintTopicText);
        return isValid;
    }

    // Validates and updates Evidence Title field
    private boolean updateAndCheckEvidenceTitle() {
        titleText.setText(EvidenceSession.title);
        boolean isValid = EvidenceSession.title != null && titleText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, titleText);
        return isValid;
    }

    // Validates and updates Evidence Type field
    private boolean updateAndCheckEvidenceType() {
        typeText.setText(EvidenceSession.type);
        boolean isValid = EvidenceSession.type != null && typeText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, typeText);
        return isValid;
    }

    // Validates and updates Storage Location field
    private boolean updateAndCheckStorageLocation() {
        storageLocationText.setText(EvidenceSession.storageLocation);
        boolean isValid = EvidenceSession.storageLocation != null && storageLocationText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, storageLocationText);
        return isValid;
    }

    // Validates and updates Description field
    private boolean updateAndCheckDescription() {
        descriptionText.setText(EvidenceSession.description);
        boolean isValid = EvidenceSession.description != null && descriptionText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, descriptionText);
        return isValid;
    }

    // Action Listners 
    private void initActionListners() {
        MouseUtil.addMouseActionToAll((evt) -> complaintTopicAction(), complaintTopicText, complaintTopicButton);
        MouseUtil.addMouseActionToAll((evt) -> storageLocationAction(), storageLocationText, storageLocationButton);
        MouseUtil.addMouseActionToAll((evt) -> evidenceTitleAction(), titleText, titleButton);
        MouseUtil.addMouseActionToAll((evt) -> evidenceTypeAction(), typeText, typeButton);
        MouseUtil.addMouseActionToAll((evt) -> descriptionAction(), descriptionText, descriptionButton);
    }

    // Check all fields are entered
    private boolean checkAllFieldsAreEntered() {

        boolean complaintTopicEntered = updateAndCheckComplaintTopic();
        boolean titleEntered = updateAndCheckEvidenceTitle();
        boolean typeEntered = updateAndCheckEvidenceType();
        boolean storageLocationEntered = updateAndCheckStorageLocation();
        boolean descriptionEntered = updateAndCheckDescription();
        return (complaintTopicEntered && titleEntered && typeEntered && storageLocationEntered && descriptionEntered);
    }

    // Resets fields color effects
    private void resetFieldsEffects() {
        ((EffectTextField) complaintTopicText).resetEffect();
        ((EffectTextField) storageLocationText).resetEffect();
        ((EffectTextField) titleText).resetEffect();
        ((EffectTextField) typeText).resetEffect();
        ((EffectTextArea) descriptionText).resetEffect();
    }

    // Save Button Function
    private void save() {
        // check all fields are entered
        if (!checkAllFieldsAreEntered()) {
            Helper.showError("Enter all the fields");
            return;
        }
        // store the data into object
        Evidence evidence = new Evidence();
        evidence.setComplaintId(EvidenceSession.complaintId);
        evidence.setTitle(EvidenceSession.title);
        evidence.setDescription(EvidenceSession.description);
        evidence.setType(EvidenceSession.type);
        evidence.setStorageLocation(EvidenceSession.storageLocation);
        evidence.setRecordedBy(GlobalSession.officerId);

        System.out.println(evidence.toString());

        // store data in database
        boolean success = InsertDAO.insertEvidence(evidence);

        Helper.handleDatabaseOperation("Evidence", EvidenceSession.title, success, "registered", this::clear);

    }

    // Clear Button Function
    private void clear() {
        resetFieldsEffects();
        EvidenceSession.resetFormValues();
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
        complaintTopicPanel = new javax.swing.JPanel();
        complaintTopicLabel = new BoldLabel();
        complaintTopicText = new EffectTextField();
        complaintTopicButton = new EditButton();
        titlePanel = new javax.swing.JPanel();
        titleLabel = new BoldLabel();
        titleText = new EffectTextField();
        titleButton = new EditButton();
        typePanel = new javax.swing.JPanel();
        typeLabel = new BoldLabel();
        typeText = new EffectTextField();
        typeButton = new EditButton();
        formRightPanel = new javax.swing.JPanel();
        storageLocationPanel = new javax.swing.JPanel();
        storageLocationLabel = new BoldLabel();
        storageLocationText = new EffectTextField();
        storageLocationButton = new EditButton();
        descriptionPanel = new javax.swing.JPanel();
        descriptionLabel = new BoldLabel();
        descriptionButton = new EditButton();
        descriptionText = new EffectTextArea();
        buttonPanel = new javax.swing.JPanel();
        saveButton = new SaveButton();
        clearButton = new ClearButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        background.setPreferredSize(new java.awt.Dimension(922, 500));

        formContainer.setPreferredSize(new java.awt.Dimension(904, 481));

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
        formLeftPanel.setPreferredSize(new java.awt.Dimension(446, 320));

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

        titlePanel.setOpaque(false);

        titleText.setEditable(false);
        titleText.setPreferredSize(new java.awt.Dimension(320, 35));

        titleButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout titlePanelLayout = new javax.swing.GroupLayout(titlePanel);
        titlePanel.setLayout(titlePanelLayout);
        titlePanelLayout.setHorizontalGroup(
            titlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(titlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(titlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titleLabel)
                    .addComponent(titleText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(titleButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        titlePanelLayout.setVerticalGroup(
            titlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(titlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(titlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titleText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(titleButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                    .addComponent(typeText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(typeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        typePanelLayout.setVerticalGroup(
            typePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(typePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(typeLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(typePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(typeText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(typeButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout formLeftPanelLayout = new javax.swing.GroupLayout(formLeftPanel);
        formLeftPanel.setLayout(formLeftPanelLayout);
        formLeftPanelLayout.setHorizontalGroup(
            formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLeftPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(typePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(titlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(complaintTopicPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(34, 34, 34))
        );
        formLeftPanelLayout.setVerticalGroup(
            formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLeftPanelLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(complaintTopicPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(titlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(typePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );

        formRightPanel.setBackground(new java.awt.Color(255, 51, 51));
        formRightPanel.setOpaque(false);
        formRightPanel.setPreferredSize(new java.awt.Dimension(446, 320));

        storageLocationPanel.setOpaque(false);

        storageLocationText.setEditable(false);
        storageLocationText.setPreferredSize(new java.awt.Dimension(320, 35));

        storageLocationButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout storageLocationPanelLayout = new javax.swing.GroupLayout(storageLocationPanel);
        storageLocationPanel.setLayout(storageLocationPanelLayout);
        storageLocationPanelLayout.setHorizontalGroup(
            storageLocationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(storageLocationPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(storageLocationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(storageLocationLabel)
                    .addGroup(storageLocationPanelLayout.createSequentialGroup()
                        .addComponent(storageLocationText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(storageLocationButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        storageLocationPanelLayout.setVerticalGroup(
            storageLocationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(storageLocationPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(storageLocationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(storageLocationButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(storageLocationPanelLayout.createSequentialGroup()
                        .addComponent(storageLocationLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(storageLocationText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(8, 8, 8))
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
                .addContainerGap())
        );

        javax.swing.GroupLayout formRightPanelLayout = new javax.swing.GroupLayout(formRightPanel);
        formRightPanel.setLayout(formRightPanelLayout);
        formRightPanelLayout.setHorizontalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(descriptionPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(storageLocationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34))
        );
        formRightPanelLayout.setVerticalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(storageLocationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(descriptionPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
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
                .addGroup(formContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(formTitleBar, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, formContainerLayout.createSequentialGroup()
                        .addComponent(formLeftPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(formRightPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(buttonPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 898, Short.MAX_VALUE))
                .addGap(0, 0, 0))
        );
        formContainerLayout.setVerticalGroup(
            formContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formContainerLayout.createSequentialGroup()
                .addComponent(formTitleBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addGroup(formContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(formRightPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(formLeftPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0)
                .addComponent(buttonPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 922, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, backgroundLayout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(formContainer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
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
    private javax.swing.JButton descriptionButton;
    private javax.swing.JLabel descriptionLabel;
    private javax.swing.JPanel descriptionPanel;
    private javax.swing.JTextArea descriptionText;
    private javax.swing.JPanel formContainer;
    private javax.swing.JPanel formLeftPanel;
    private javax.swing.JPanel formRightPanel;
    private javax.swing.JLabel formTitle;
    private javax.swing.JPanel formTitleBar;
    private javax.swing.JButton saveButton;
    private javax.swing.JButton storageLocationButton;
    private javax.swing.JLabel storageLocationLabel;
    private javax.swing.JPanel storageLocationPanel;
    private javax.swing.JTextField storageLocationText;
    private javax.swing.JButton titleButton;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JPanel titlePanel;
    private javax.swing.JTextField titleText;
    private javax.swing.JButton typeButton;
    private javax.swing.JLabel typeLabel;
    private javax.swing.JPanel typePanel;
    private javax.swing.JTextField typeText;
    // End of variables declaration//GEN-END:variables
}
