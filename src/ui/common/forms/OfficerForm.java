package ui.common.forms;

import ui.common.popup_fields.ComboBoxPopup;
import ui.common.popup_fields.DateSelectorPopup;
import ui.common.popup_fields.PersonSelectorPopup;
import ui.common.popup_fields.StationSelectorPopup;
import ui.common.popup_fields.TextFieldPopup;
import ui.views.ViewPanel;
import utility.custom_ui_components.fields.EffectTextField;
import utility.custom_ui_components.background.BlurBackground;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.ClearButton;
import utility.custom_ui_components.buttons.CloseButton;
import utility.custom_ui_components.buttons.EditButton;
import utility.custom_ui_components.buttons.SaveButton;
import utility.custom_ui_components.labels.BoldLabel;
import utility.theme.colors.LabelColors;
import utility.custom_ui_components.image.MakeRoundedProfile;
import data.model.Officer;
import dao.base.InsertDAO;
import java.awt.Color;
import utility.helper.Helper;
import data.session.OfficerSession;
import javax.swing.Icon;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import data.session.GlobalSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.FieldActionHelper;
import utility.others.MouseUtil;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;

public class OfficerForm extends javax.swing.JFrame {

    private static String type;
    Icon icon;

    // Constructor
    public OfficerForm(String type) {
        OfficerForm.type = type;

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

        // get basic colors
        Color primaryLabel = LabelColors.PRIMARY_LABEL_COLOR;
        Color solidLabel = LabelColors.SOLID_LABEL_COLOR;

        UserInterfaceHelper.handleFormMode(type, buttonPanel, saveButton, clearButton);

        // Apply background and form settings
        this.setBackground(ThemeManager.TRANSPARENT_BG);
        UserInterfaceHelper.applyBackgroundForForms((CustomBackground) formContainer, background);

        // Title
        formTitleBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.FORM_BORDER));

        UserInterfaceHelper.applyBoldLabel(formTitle, type +" Officer", 32, solidLabel);

        // Officer Photo
        icon = new MakeRoundedProfile(OfficerSession.photo, 180, 180);
        photoLabel.setIcon(icon);

        // Labels
        UserInterfaceHelper.applyBoldLabel(fullNameLabel, "Officer Full Name", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel(stationNameLabel, "Station Name", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel(badgeNumberLabel, "Badge Number", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel(rankLabel, "Officer Rank", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel(dateOfJoiningLabel, "Date of Joining", 16, primaryLabel);

        // Text Filed -> placeholders
        ((EffectTextField) fullNameText).setPlaceholder("Enter Full Name");
        ((EffectTextField) stationNameText).setPlaceholder("Enter Station Name");
        ((EffectTextField) badgeNumberText).setPlaceholder("Enter Badge Number");
        ((EffectTextField) rankText).setPlaceholder("Enter Rank Name");
        ((EffectTextField) dateOfJoiningText).setPlaceholder("Enter Date of joining (DD - MM - YYYY)");

    }

    // Officer Full Name Label
    private void fullNameAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(fullNameText, new PersonSelectorPopup(this, true, "Officer Name", type), this::updateAndCheckFullName);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(fullNameText, new PersonSelectorPopup(this, true, "Officer Name", type), this::loadLabels);
        }
    }

    // Station Name Label
    private void stationNameAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(stationNameText, new StationSelectorPopup(this, true, "Station Name", type), this::updateAndCheckStationName);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(stationNameText, new StationSelectorPopup(this, true, "Station Name", type), this::loadLabels);
        }
    }

    // Badge Number Label
    private void badgeNumberAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(badgeNumberText, new TextFieldPopup(this, true, "Badge Number", type), this::updateAndCheckBadgeNumber);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(badgeNumberText, new TextFieldPopup(this, true, "Badge Number", type), this::loadLabels);
        }
    }

    // Rank Label
    private void rankNameAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(rankText, new ComboBoxPopup(this, true, "Officer Rank", type), this::updateAndCheckRank);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(rankText, new ComboBoxPopup(this, true, "Officer Rank", type), this::loadLabels);
        }
    }

    // Date of Joining Label
    private void dateOfJoiningAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(dateOfJoiningText, new DateSelectorPopup(this, true, "Date of Joining", type), this::updateAndCheckDateOfJoining);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(dateOfJoiningText, new DateSelectorPopup(this, true, "Date of Joining", type), this::loadLabels);
        }
    }

    // function to load the text fields and images 
    private void loadLabels() {
        photoLabel.setIcon(new MakeRoundedProfile(OfficerSession.photo, 180, 180));
        fullNameText.setText(OfficerSession.fullName);
        stationNameText.setText(OfficerSession.stationName);
        badgeNumberText.setText(OfficerSession.badgeNumber);
        rankText.setText(OfficerSession.rank);
        dateOfJoiningText.setText(OfficerSession.dateOfJoining);
    }

    // Validates and updates Full Name field
    private boolean updateAndCheckFullName() {
        fullNameText.setText(OfficerSession.fullName);
        icon = new MakeRoundedProfile(OfficerSession.photo, 180, 180);
        photoLabel.setIcon(icon);
        boolean isValid = OfficerSession.fullName != null && OfficerSession.personId != null && fullNameText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, fullNameText);
        return isValid;
    }

    // Validates and updates Station Name field
    private boolean updateAndCheckStationName() {
        stationNameText.setText(OfficerSession.stationName);
        boolean isValid = OfficerSession.stationName != null && OfficerSession.stationId != null && stationNameText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, stationNameText);
        return isValid;
    }

    // Validates and updates Badge Number field
    private boolean updateAndCheckBadgeNumber() {
        badgeNumberText.setText(OfficerSession.badgeNumber);
        boolean isValid = OfficerSession.badgeNumber != null && badgeNumberText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, badgeNumberText);
        return isValid;
    }

    // Validates and updates Rank field
    private boolean updateAndCheckRank() {
        rankText.setText(OfficerSession.rank);
        boolean isValid = OfficerSession.rank != null && rankText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, rankText);
        return isValid;
    }

    // Validates and updates Date of Joining field
    private boolean updateAndCheckDateOfJoining() {
        dateOfJoiningText.setText(OfficerSession.dateOfJoining);
        boolean isValid = OfficerSession.dateOfJoining != null && dateOfJoiningText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, dateOfJoiningText);
        return isValid;
    }

    // Action Listners 
    private void initActionListners() {
        MouseUtil.addMouseActionToAll((evt) -> fullNameAction(), fullNameText, fullNameButton);
        MouseUtil.addMouseActionToAll((evt) -> stationNameAction(), stationNameText, stationNameButton);
        MouseUtil.addMouseActionToAll((evt) -> badgeNumberAction(), badgeNumberText, badgeNumberButton);
        MouseUtil.addMouseActionToAll((evt) -> rankNameAction(), rankText, rankButton);
        MouseUtil.addMouseActionToAll((evt) -> dateOfJoiningAction(), dateOfJoiningText, dateOfJoiningButton);
    }

    // Check all fields are entered
    private boolean checkAllFieldsAreEntered() {
        boolean fullNameEntered = updateAndCheckFullName();
        boolean stationNameEntered = updateAndCheckStationName();
        boolean badgeNumberEntered = updateAndCheckBadgeNumber();
        boolean rankEntered = updateAndCheckRank();
        boolean dateOfJoiningEnterd = updateAndCheckDateOfJoining();
        return (fullNameEntered && stationNameEntered && badgeNumberEntered && rankEntered && dateOfJoiningEnterd);
    }

    // Resets fields color effects
    private void resetFieldsEffects() {
        ((EffectTextField) fullNameText).resetEffect();
        ((EffectTextField) stationNameText).resetEffect();
        ((EffectTextField) badgeNumberText).resetEffect();
        ((EffectTextField) rankText).resetEffect();
        ((EffectTextField) dateOfJoiningText).resetEffect();
    }

    // Save Button Function
    private void save() {
        // check all fields are entered
        if (!checkAllFieldsAreEntered()) {
            Helper.showError("Enter all the fields");
            return;
        }

        // store the data into object
        Officer officer = new Officer();
        officer.setPersonId(OfficerSession.personId);
        officer.setStationId(OfficerSession.stationId);
        officer.setBadgeNumber(OfficerSession.badgeNumber);
        officer.setRankName(OfficerSession.rank);
        officer.setDateOfJoining(OfficerSession.dateOfJoining);

        // store data in database
        boolean success = InsertDAO.insertOfficer(officer);
        Helper.handleDatabaseOperation("Officer", OfficerSession.fullName, success, "registered", this::clear);
    }

    // Clear Button Function
    private void clear() {
        resetFieldsEffects();
        OfficerSession.resetFormValues();
        icon = new MakeRoundedProfile(OfficerSession.photo, 180, 180);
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
        stationNamePanel = new javax.swing.JPanel();
        stationNameLabel = new BoldLabel();
        stationNameText = new EffectTextField();
        stationNameButton = new EditButton();
        badgeNumberPanel = new javax.swing.JPanel();
        badgeNumberLabel = new BoldLabel();
        badgeNumberText = new EffectTextField();
        badgeNumberButton = new EditButton();
        rankPanel = new javax.swing.JPanel();
        rankLabel = new BoldLabel();
        rankText = new EffectTextField();
        rankButton = new EditButton();
        dateOfJoiningPanel = new javax.swing.JPanel();
        dateOfJoiningLabel = new BoldLabel();
        dateOfJoiningText = new EffectTextField();
        dateOfJoiningButton = new EditButton();
        buttonPanel = new javax.swing.JPanel();
        saveButton = new SaveButton();
        clearButton = new ClearButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        formContainer.setPreferredSize(new java.awt.Dimension(910, 580));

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
                .addGap(26, 26, 26))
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
                .addGap(42, 42, 42))
        );

        formRightPanel.setBackground(new java.awt.Color(255, 51, 51));
        formRightPanel.setOpaque(false);
        formRightPanel.setPreferredSize(new java.awt.Dimension(452, 384));

        stationNamePanel.setOpaque(false);

        stationNameText.setEditable(false);
        stationNameText.setPreferredSize(new java.awt.Dimension(320, 35));

        stationNameButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout stationNamePanelLayout = new javax.swing.GroupLayout(stationNamePanel);
        stationNamePanel.setLayout(stationNamePanelLayout);
        stationNamePanelLayout.setHorizontalGroup(
            stationNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stationNamePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(stationNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(stationNameLabel)
                    .addComponent(stationNameText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(stationNameButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        stationNamePanelLayout.setVerticalGroup(
            stationNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stationNamePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(stationNameLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(stationNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(stationNameButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(stationNameText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        badgeNumberPanel.setOpaque(false);

        badgeNumberText.setEditable(false);
        badgeNumberText.setPreferredSize(new java.awt.Dimension(320, 35));

        badgeNumberButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout badgeNumberPanelLayout = new javax.swing.GroupLayout(badgeNumberPanel);
        badgeNumberPanel.setLayout(badgeNumberPanelLayout);
        badgeNumberPanelLayout.setHorizontalGroup(
            badgeNumberPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(badgeNumberPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(badgeNumberPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(badgeNumberLabel)
                    .addComponent(badgeNumberText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(badgeNumberButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        badgeNumberPanelLayout.setVerticalGroup(
            badgeNumberPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(badgeNumberPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(badgeNumberLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(badgeNumberPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(badgeNumberText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(badgeNumberButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        rankPanel.setOpaque(false);

        rankText.setEditable(false);
        rankText.setPreferredSize(new java.awt.Dimension(320, 35));

        rankButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout rankPanelLayout = new javax.swing.GroupLayout(rankPanel);
        rankPanel.setLayout(rankPanelLayout);
        rankPanelLayout.setHorizontalGroup(
            rankPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rankPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(rankPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rankLabel)
                    .addComponent(rankText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 12, Short.MAX_VALUE)
                .addComponent(rankButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        rankPanelLayout.setVerticalGroup(
            rankPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rankPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rankLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(rankPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(rankButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rankText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        dateOfJoiningPanel.setOpaque(false);

        dateOfJoiningText.setEditable(false);
        dateOfJoiningText.setPreferredSize(new java.awt.Dimension(320, 35));

        dateOfJoiningButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout dateOfJoiningPanelLayout = new javax.swing.GroupLayout(dateOfJoiningPanel);
        dateOfJoiningPanel.setLayout(dateOfJoiningPanelLayout);
        dateOfJoiningPanelLayout.setHorizontalGroup(
            dateOfJoiningPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dateOfJoiningPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(dateOfJoiningPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dateOfJoiningLabel)
                    .addComponent(dateOfJoiningText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(dateOfJoiningButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        dateOfJoiningPanelLayout.setVerticalGroup(
            dateOfJoiningPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dateOfJoiningPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(dateOfJoiningLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(dateOfJoiningPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(dateOfJoiningButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(dateOfJoiningText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout formRightPanelLayout = new javax.swing.GroupLayout(formRightPanel);
        formRightPanel.setLayout(formRightPanelLayout);
        formRightPanelLayout.setHorizontalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(dateOfJoiningPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rankPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(stationNamePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(badgeNumberPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(34, 34, 34))
        );
        formRightPanelLayout.setVerticalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(stationNamePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(badgeNumberPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(rankPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(dateOfJoiningPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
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
                    .addComponent(formLeftPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)
                    .addComponent(formRightPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE))
                .addGap(0, 0, 0)
                .addComponent(buttonPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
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
            .addGap(0, 560, Short.MAX_VALUE)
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
    private javax.swing.JButton badgeNumberButton;
    private javax.swing.JLabel badgeNumberLabel;
    private javax.swing.JPanel badgeNumberPanel;
    private javax.swing.JTextField badgeNumberText;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton closeButton;
    private javax.swing.JButton dateOfJoiningButton;
    private javax.swing.JLabel dateOfJoiningLabel;
    private javax.swing.JPanel dateOfJoiningPanel;
    private javax.swing.JTextField dateOfJoiningText;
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
    private javax.swing.JButton rankButton;
    private javax.swing.JLabel rankLabel;
    private javax.swing.JPanel rankPanel;
    private javax.swing.JTextField rankText;
    private javax.swing.JButton saveButton;
    private javax.swing.JButton stationNameButton;
    private javax.swing.JLabel stationNameLabel;
    private javax.swing.JPanel stationNamePanel;
    private javax.swing.JTextField stationNameText;
    // End of variables declaration//GEN-END:variables
}
