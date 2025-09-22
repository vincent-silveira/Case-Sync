package ui.common.forms;

import ui.common.popup_fields.AddressPopup;
import ui.common.popup_fields.TextFieldPopup;
import ui.views.ViewPanel;
import utility.custom_ui_components.background.BlurBackground;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.buttons.ClearButton;
import utility.custom_ui_components.buttons.CloseButton;
import utility.custom_ui_components.buttons.EditButton;
import utility.custom_ui_components.buttons.SaveButton;
import utility.custom_ui_components.fields.EffectTextField;
import utility.custom_ui_components.labels.BoldLabel;
import utility.theme.colors.LabelColors;
import utility.helper.Helper;
import dao.base.InsertDAO;
import java.awt.Color;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import data.model.Station;
import data.session.GlobalSession;
import data.session.StationSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.FieldActionHelper;
import utility.others.MouseUtil;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;

public class StationForm extends javax.swing.JFrame {

    private static String type;

    // Constructor
    public StationForm(String type) {
        StationForm.type = type;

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
        UserInterfaceHelper.applyBoldLabel((BoldLabel) formTitle, type +" Station", 32, solidLabel);

        // Labels
        UserInterfaceHelper.applyBoldLabel((BoldLabel) stationLabel, "Name", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) phoneLabel, "Phone", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) emailLabel, "Email", 16, primaryLabel);
        UserInterfaceHelper.applyBoldLabel((BoldLabel) addressLabel, "Address", 16, primaryLabel);

        // Text Field placeholders
        ((EffectTextField) stationText).setPlaceholder("Enter Station Name");
        ((EffectTextField) phoneText).setPlaceholder("Enter Phone Number");
        ((EffectTextField) emailText).setPlaceholder("Enter Email");
        ((EffectTextField) stateText).setPlaceholder("Enter State");
        ((EffectTextField) cityText).setPlaceholder("Enter City");
        ((EffectTextField) districtText).setPlaceholder("Enter District");
        ((EffectTextField) pinCodeText).setPlaceholder("Enter Pin-Code");
    }

    // Station Name Label
    private void stationNameAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(stationText, new TextFieldPopup(this, true, "Station Name", type), this::updateAndCheckStationName);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(stationText, new TextFieldPopup(this, true, "Station Name", type), this::loadLabels);
        }
    }

    // Phone Label
    private void phoneAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(phoneText, new TextFieldPopup(this, true, "Phone", type), this::updateAndCheckPhone);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(phoneText, new TextFieldPopup(this, true, "Phone", type), this::loadLabels);
        }
    }

    // Email Label
    private void emailAction() {
        if (type.equals("Add")) {
            FieldActionHelper.performFieldAction(emailText, new TextFieldPopup(this, true, "Email", type), this::updateAndCheckEmail);
        } else if (type.equals("Edit")) {
            FieldActionHelper.handleTextFieldAction(emailText, new TextFieldPopup(this, true, "Email", type), this::loadLabels);
        }
    }

    // Address Label
    private void addressAction() {
        ((EffectTextField) stateText).setBlueEffect();
        ((EffectTextField) cityText).setBlueEffect();
        ((EffectTextField) districtText).setBlueEffect();
        ((EffectTextField) pinCodeText).setBlueEffect();

        
        AddressPopup addr = new AddressPopup(this, true, "Station Address", type);
        addr.setOpacity(0);
        addr.setVisible(true);

        ((EffectTextField) stateText).resetEffect();
        ((EffectTextField) cityText).resetEffect();
        ((EffectTextField) districtText).resetEffect();
        ((EffectTextField) pinCodeText).resetEffect();

        if (type.equals("Add")) {
            updateAndCheckAddress();
        } else if (type.equals("Edit")) {
            loadLabels();
        }
    }

    // function to load the text fields and images 
    private void loadLabels() {
        stationText.setText(StationSession.stationName);
        stateText.setText(StationSession.state);
        cityText.setText(StationSession.city);
        districtText.setText(StationSession.district);
        pinCodeText.setText(StationSession.pinCode);
        phoneText.setText(StationSession.phone);
        emailText.setText(StationSession.email);
    }

    // Validates and updates Station Name field
    private boolean updateAndCheckStationName() {
        stationText.setText(StationSession.stationName);
        boolean isValid = StationSession.stationName != null && stationText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, stationText);
        return isValid;
    }

    // Validates and updates Phone field
    private boolean updateAndCheckPhone() {
        phoneText.setText(StationSession.phone);
        boolean isValid = StationSession.phone != null && phoneText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, phoneText);
        return isValid;
    }

    // Validates and updates Email field
    private boolean updateAndCheckEmail() {
        emailText.setText(StationSession.email);
        boolean isValid = StationSession.email != null && emailText.getText() != null;
        FieldActionHelper.applyValidationEffect(isValid, emailText);
        return isValid;
    }

    // Validates and updates Address fields (State, City, District, Pin Code)
    private boolean updateAndCheckAddress() {
        stateText.setText(StationSession.state);
        cityText.setText(StationSession.city);
        districtText.setText(StationSession.district);
        pinCodeText.setText(StationSession.pinCode);

        boolean isValid = StationSession.state != null && StationSession.city != null && StationSession.district != null && StationSession.pinCode != null
            && stateText.getText() != null && cityText.getText() != null && districtText.getText() != null && pinCodeText.getText() != null;

        FieldActionHelper.applyValidationEffect(isValid, stateText);
        FieldActionHelper.applyValidationEffect(isValid, cityText);
        FieldActionHelper.applyValidationEffect(isValid, districtText);
        FieldActionHelper.applyValidationEffect(isValid, pinCodeText);

        return isValid;
    }

    // Action Listners 
    private void initActionListners() {
        MouseUtil.addMouseActionToAll((evt) -> stationNameAction(), stationText, stationNameButton);
        MouseUtil.addMouseActionToAll((evt) -> addressAction(), stateText, cityText, districtText, pinCodeText, addressButton);
        MouseUtil.addMouseActionToAll((evt) -> phoneAction(), phoneText, phoneButton);
        MouseUtil.addMouseActionToAll((evt) -> emailAction(), emailText, emailButton);
    }

    // Check all fields are entered
    private boolean checkAllFieldsAreEntered() {

        boolean stationNameEntered = updateAndCheckStationName();
        boolean phoneEntered = updateAndCheckPhone();
        boolean emailEntered = updateAndCheckEmail();
        boolean addressEntered = updateAndCheckAddress();

        return (stationNameEntered && phoneEntered && emailEntered && addressEntered);
    }

    // Resets fields color effects
    private void resetFieldsEffects() {
        ((EffectTextField) stationText).resetEffect();
        ((EffectTextField) phoneText).resetEffect();
        ((EffectTextField) emailText).resetEffect();
        ((EffectTextField) stateText).resetEffect();
        ((EffectTextField) cityText).resetEffect();
        ((EffectTextField) districtText).resetEffect();
        ((EffectTextField) pinCodeText).resetEffect();

    }

    private void save() {
        // check all fields are entered
        if (!checkAllFieldsAreEntered()) {
            Helper.showError("Enter all the fields");
            return;
        }

        // store the data into object
        Station station = new Station();
        station.setStationId(StationSession.stationId);
        station.setStationName(StationSession.stationName);
        station.setPhone(StationSession.phone);
        station.setEmail(StationSession.email);
        station.setState(StationSession.state);
        station.setCity(StationSession.city);
        station.setDistrict(StationSession.district);
        station.setPinCode(StationSession.pinCode);

        // store data in database
        boolean success = InsertDAO.insertStation(station);
        Helper.handleDatabaseOperation("Station", StationSession.stationName, success, "registered", this::clear);

    }

    // Clear Button Function
    private void clear() {
        resetFieldsEffects();
        StationSession.resetFormValues();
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
        stationNamePanel = new javax.swing.JPanel();
        stationLabel = new BoldLabel();
        stationText = new EffectTextField();
        stationNameButton = new EditButton();
        phonePanel = new javax.swing.JPanel();
        phoneLabel = new BoldLabel();
        phoneText = new EffectTextField();
        phoneButton = new EditButton();
        emailPanel = new javax.swing.JPanel();
        emailLabel = new BoldLabel();
        emailText = new EffectTextField();
        emailButton = new EditButton();
        formRightPanel = new javax.swing.JPanel();
        addressPanel = new javax.swing.JPanel();
        addressLabel = new BoldLabel();
        stateText = new EffectTextField();
        addressButton = new EditButton();
        districtText = new EffectTextField();
        cityText = new EffectTextField();
        pinCodeText = new EffectTextField();
        buttonPanel = new javax.swing.JPanel();
        saveButton = new SaveButton();
        clearButton = new ClearButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        background.setPreferredSize(new java.awt.Dimension(922, 500));

        formContainer.setPreferredSize(new java.awt.Dimension(910, 500));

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

        stationNamePanel.setOpaque(false);

        stationText.setEditable(false);
        stationText.setPreferredSize(new java.awt.Dimension(320, 35));

        stationNameButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout stationNamePanelLayout = new javax.swing.GroupLayout(stationNamePanel);
        stationNamePanel.setLayout(stationNamePanelLayout);
        stationNamePanelLayout.setHorizontalGroup(
            stationNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stationNamePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(stationNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(stationLabel)
                    .addGroup(stationNamePanelLayout.createSequentialGroup()
                        .addComponent(stationText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(stationNameButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        stationNamePanelLayout.setVerticalGroup(
            stationNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stationNamePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(stationLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(stationNamePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(stationNamePanelLayout.createSequentialGroup()
                        .addComponent(stationText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(stationNameButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        phonePanel.setOpaque(false);

        phoneText.setEditable(false);
        phoneText.setPreferredSize(new java.awt.Dimension(320, 35));

        phoneButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout phonePanelLayout = new javax.swing.GroupLayout(phonePanel);
        phonePanel.setLayout(phonePanelLayout);
        phonePanelLayout.setHorizontalGroup(
            phonePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(phonePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(phonePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(phoneLabel)
                    .addComponent(phoneText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(phoneButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        phonePanelLayout.setVerticalGroup(
            phonePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(phonePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(phoneLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(phonePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(phoneText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(phoneButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        emailPanel.setOpaque(false);

        emailText.setEditable(false);
        emailText.setPreferredSize(new java.awt.Dimension(320, 35));

        emailButton.setPreferredSize(new java.awt.Dimension(40, 30));

        javax.swing.GroupLayout emailPanelLayout = new javax.swing.GroupLayout(emailPanel);
        emailPanel.setLayout(emailPanelLayout);
        emailPanelLayout.setHorizontalGroup(
            emailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(emailPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(emailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(emailLabel)
                    .addComponent(emailText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(emailButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        emailPanelLayout.setVerticalGroup(
            emailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(emailPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(emailLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(emailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(emailText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout formLeftPanelLayout = new javax.swing.GroupLayout(formLeftPanel);
        formLeftPanel.setLayout(formLeftPanelLayout);
        formLeftPanelLayout.setHorizontalGroup(
            formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLeftPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(emailPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(phonePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(stationNamePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(34, 34, 34))
        );
        formLeftPanelLayout.setVerticalGroup(
            formLeftPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLeftPanelLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(stationNamePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(phonePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(emailPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
        );

        formRightPanel.setBackground(new java.awt.Color(255, 51, 51));
        formRightPanel.setOpaque(false);
        formRightPanel.setPreferredSize(new java.awt.Dimension(446, 320));

        addressPanel.setOpaque(false);

        stateText.setEditable(false);
        stateText.setPreferredSize(new java.awt.Dimension(320, 35));

        addressButton.setPreferredSize(new java.awt.Dimension(40, 30));

        districtText.setEditable(false);
        districtText.setPreferredSize(new java.awt.Dimension(320, 35));

        cityText.setEditable(false);
        cityText.setPreferredSize(new java.awt.Dimension(320, 35));

        pinCodeText.setEditable(false);
        pinCodeText.setPreferredSize(new java.awt.Dimension(320, 35));

        javax.swing.GroupLayout addressPanelLayout = new javax.swing.GroupLayout(addressPanel);
        addressPanel.setLayout(addressPanelLayout);
        addressPanelLayout.setHorizontalGroup(
            addressPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addressPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(addressPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(addressPanelLayout.createSequentialGroup()
                        .addGroup(addressPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(districtText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(pinCodeText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(addressButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(addressPanelLayout.createSequentialGroup()
                        .addGroup(addressPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(addressLabel)
                            .addComponent(stateText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cityText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        addressPanelLayout.setVerticalGroup(
            addressPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addressPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(addressLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(stateText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cityText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(districtText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(addressPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pinCodeText, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addressButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout formRightPanelLayout = new javax.swing.GroupLayout(formRightPanel);
        formRightPanel.setLayout(formRightPanelLayout);
        formRightPanelLayout.setHorizontalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(addressPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );
        formRightPanelLayout.setVerticalGroup(
            formRightPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formRightPanelLayout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addComponent(addressPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62))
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
                .addGroup(formContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(formLeftPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(formRightPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                    .addComponent(formContainer, javax.swing.GroupLayout.PREFERRED_SIZE, 904, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(12, Short.MAX_VALUE)))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 512, Short.MAX_VALUE)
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
    private javax.swing.JButton addressButton;
    private javax.swing.JLabel addressLabel;
    private javax.swing.JPanel addressPanel;
    private javax.swing.JPanel background;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JTextField cityText;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton closeButton;
    private javax.swing.JTextField districtText;
    private javax.swing.JButton emailButton;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JPanel emailPanel;
    private javax.swing.JTextField emailText;
    private javax.swing.JPanel formContainer;
    private javax.swing.JPanel formLeftPanel;
    private javax.swing.JPanel formRightPanel;
    private javax.swing.JLabel formTitle;
    private javax.swing.JPanel formTitleBar;
    private javax.swing.JButton phoneButton;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JPanel phonePanel;
    private javax.swing.JTextField phoneText;
    private javax.swing.JTextField pinCodeText;
    private javax.swing.JButton saveButton;
    private javax.swing.JTextField stateText;
    private javax.swing.JLabel stationLabel;
    private javax.swing.JButton stationNameButton;
    private javax.swing.JPanel stationNamePanel;
    private javax.swing.JTextField stationText;
    // End of variables declaration//GEN-END:variables
}
