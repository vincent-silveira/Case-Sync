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
import dao.others.AddressDAO;
import dao.base.verify.StationVerificationDAO;
import dao.base.edit.StationUpdateDAO;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.JTextComponent;
import data.model.Address;
import data.session.OfficerSession;
import data.session.StationSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class AddressPopup extends javax.swing.JDialog {

    private final String fieldName;
    private final String formType;

    private String state = null;
    private String city = null;
    private String district = null;
    private String pinCode = null;

    EventList<String> stateNameList;
    EventList<String> cityNameList;
    EventList<String> districtNameList;
    EventList<String> pinCodeList;

    private AutoCompleteSupport<String> stateAutoCompleteSupport;
    private AutoCompleteSupport<String> cityAutoCompleteSupport;
    private AutoCompleteSupport<String> districtAutoCompleteSupport;
    private AutoCompleteSupport<String> pinCodeAutoCompleteSupport;

    private Timer debounceTimer;
    private static final int DEBOUNCE_DELAY = 500;

    public AddressPopup(java.awt.Frame parent, boolean modal, String fieldName, String formType) {
        super(parent, modal);
        this.fieldName = fieldName;
        this.formType = formType;
        
        setUndecorated(true);
        SwingUtilities.invokeLater(() -> {
            UserInterfaceHelper.setFullScreen(this);
        });

        initComponents();
        applyTheme();
        initAddressLists();
        addListeners();
        putValues();
    }

    // function to apply colors and set values for labels
    private void applyTheme() {
        this.setBackground(ThemeManager.TRANSPARENT_BG);
        UserInterfaceHelper.applyBackgroundForFromFields((CustomBackground) form, background);
        
        // title
        titleBackground.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.BORDER_COLOR));
        UserInterfaceHelper.applyBoldLabel(titleLabel, formType + " " + fieldName, 24, LabelColors.SOLID_LABEL_COLOR);

        // labels
        UserInterfaceHelper.applyBoldLabel(stateLabel, "State", 16, LabelColors.PRIMARY_LABEL_COLOR);
        UserInterfaceHelper.applyBoldLabel(cityLabel, "City", 16, LabelColors.PRIMARY_LABEL_COLOR);
        UserInterfaceHelper.applyBoldLabel(districtLabel, "District", 16, LabelColors.PRIMARY_LABEL_COLOR);
        UserInterfaceHelper.applyBoldLabel(pinCodeLabel, "Postal-Area Code", 16, LabelColors.PRIMARY_LABEL_COLOR);

        // set cb uneditable
        stateCB.setEditable(false);
        cityCB.setEditable(false);
        districtCB.setEditable(false);

    }

    // Initialization
    private void initAddressLists() {
        stateNameList = GlazedLists.eventList(new ArrayList<>());
        cityNameList = GlazedLists.eventList(new ArrayList<>());
        districtNameList = GlazedLists.eventList(new ArrayList<>());
        pinCodeList = GlazedLists.eventList(new ArrayList<>());

        setupAutoComplete();
    }

    private void setupAutoComplete() {
        if (stateAutoCompleteSupport != null) {
            stateAutoCompleteSupport.uninstall();
        }
        if (cityAutoCompleteSupport != null) {
            cityAutoCompleteSupport.uninstall();
        }
        if (districtAutoCompleteSupport != null) {
            districtAutoCompleteSupport.uninstall();
        }
        if (pinCodeAutoCompleteSupport != null) {
            pinCodeAutoCompleteSupport.uninstall();
        }

        stateAutoCompleteSupport = AutoCompleteSupport.install(stateCB, stateNameList);
        cityAutoCompleteSupport = AutoCompleteSupport.install(cityCB, cityNameList);
        districtAutoCompleteSupport = AutoCompleteSupport.install(districtCB, districtNameList);
        pinCodeAutoCompleteSupport = AutoCompleteSupport.install(pinCodeCB, pinCodeList);
    }

    // Listners
    private final ItemListener addressComboListener = e -> {
        if (e.getStateChange() == ItemEvent.SELECTED) {
            updateFieldsFromUI();
            loadAddressAndUpdateLists();
        }
    };

    private void attachDocumentListeners() {
        attachToComboBox(stateCB);
        attachToComboBox(cityCB);
        attachToComboBox(districtCB);
        attachToComboBox(pinCodeCB);
    }

    private void attachToComboBox(JComboBox<String> comboBox) {
        comboBox.setEditable(true);
        JTextComponent editor = (JTextComponent) comboBox.getEditor().getEditorComponent();
        editor.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                debounce();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                debounce();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                debounce();
            }

            private void debounce() {
                if (debounceTimer != null && debounceTimer.isRunning()) {
                    debounceTimer.stop();
                }
                debounceTimer = new Timer(DEBOUNCE_DELAY, evt -> {
                    debounceTimer.stop();
                    updateFieldsFromUI();
                    loadAddressAndUpdateLists();

                    // Check if the editor is empty after backspacing
                    String text = (String) comboBox.getEditor().getItem();
                    if (text == null || text.isEmpty()) {
                        // Set the value to null if the text is empty
                        comboBox.setSelectedItem(null);
                    }
                });
                debounceTimer.setRepeats(false);
                debounceTimer.start();
            }
        });
    }

    // utility methods
    private void updateFieldsFromUI() {
        state = (String) stateCB.getEditor().getItem();
        city = (String) cityCB.getEditor().getItem();
        district = (String) districtCB.getEditor().getItem();
        pinCode = (String) pinCodeCB.getEditor().getItem();
    }

    private void loadAddressAndUpdateLists() {
        Address address = AddressDAO.searchAddress(state, city, district, pinCode);
        updateComboBoxLists(address);
    }

    private void updateComboBoxLists(Address address) {
        updateEventList(stateNameList, address.getState(), stateCB);
        updateEventList(cityNameList, address.getCity(), cityCB);
        updateEventList(districtNameList, address.getDistrict(), districtCB);
        updateEventList(pinCodeList, address.getPinCode(), pinCodeCB);

    }

    private void updateEventList(EventList<String> list, List<String> newData, JComboBox<String> comboBox) {
        list.clear();
        list.addAll(newData);
        if (!comboBox.hasFocus() && newData.size() == 1) {
            comboBox.setSelectedItem(newData.get(0));
        }
    }

    // binding
    private void addListeners() {
        stateCB.addItemListener(addressComboListener);
        cityCB.addItemListener(addressComboListener);
        districtCB.addItemListener(addressComboListener);
        pinCodeCB.addItemListener(addressComboListener);
        attachDocumentListeners();
    }

    // function to set value of data
    private void setDataValue() {
        // set data value 
        if (fieldName.equalsIgnoreCase("Station address")) {
            state = StationSession.state;
            city = StationSession.city;
            district = StationSession.district;
            pinCode = StationSession.pinCode;
        }
    }

    // function to put values
    private void putValues() {
        setDataValue(); // Populate the fields with session values

        if (state != null && city != null && district != null && pinCode != null) {
            // Set ComboBox selections based on session values
            cityCB.setSelectedItem(city);
            stateCB.setSelectedItem(state);

            districtCB.setSelectedItem(district);
            pinCodeCB.setSelectedItem(pinCode);
        } else {
            // Reset selections if no data is available
            stateCB.setSelectedIndex(-1);
            cityCB.setSelectedIndex(-1);
            districtCB.setSelectedIndex(-1);
            pinCodeCB.setSelectedIndex(-1);
        }

        // Ensure the ComboBox lists are updated correctly
        loadAddressAndUpdateLists();
    }

    // function that checks values are not empty and are in proper format
    private boolean validateValues() {
        state = (String) stateCB.getSelectedItem();
        city = (String) cityCB.getSelectedItem();
        district = (String) districtCB.getSelectedItem();
        pinCode = (String) pinCodeCB.getSelectedItem();

        return !(Helper.isNullOrEmpty(state, "Select a State")
            && Helper.isNullOrEmpty(city, "Select a City")
            && Helper.isNullOrEmpty(district, "Select a District")
            && Helper.isNullOrEmpty(pinCode, "Select a Pin-Code"));
    }

    // function taht checks there are no duplicate values in database  
    private boolean verifyValues() {
        switch (fieldName.toLowerCase()) {
            case "station address" -> {
                // Check if station name is not empty
                if (StationSession.stationName == null || StationSession.stationName.isEmpty()) {
                    return true;
                }
                // Check if the station exists in the same district
                if (StationVerificationDAO.isStationExistsInSameDistrict(StationSession.stationName, district, StationSession.stationId)) {
                    Helper.showError("Station with the same name already exists in the selected city.");
                    clear();
                    return false;
                }
            }
            default -> {
            }
        }
        return true;
    }

    // function that save data to the session
    private void saveSessionData() {
        switch (fieldName.toLowerCase()) {
            case "station address" -> {
                // Set session values for station address
                StationSession.state = state;
                StationSession.city = city;
                StationSession.district = district;
                StationSession.pinCode = pinCode;
            }
            default -> {
            }
        }
    }

    // Function for edit
    private boolean edit() {
        return switch (fieldName.toLowerCase()) {
            case "station address" ->
                StationUpdateDAO.updateStationAddress(OfficerSession.officerId, state, city, district, pinCode);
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
        // Clear selections
        stateCB.setSelectedIndex(-1);
        cityCB.setSelectedIndex(-1);
        districtCB.setSelectedIndex(-1);
        pinCodeCB.setSelectedIndex(-1);

        // Reload the address list FIRST
        loadAddressAndUpdateLists();

        // Then reinstall AutoCompleteSupport with refreshed data
        setupAutoComplete();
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
        stateLabel = new BoldLabel();
        stateCB = new CustomComboBox<String>();
        cityLabel = new BoldLabel();
        cityCB = new CustomComboBox<String>();
        districtLabel = new BoldLabel();
        districtCB = new CustomComboBox<String>();
        pinCodeLabel = new BoldLabel();
        pinCodeCB = new CustomComboBox<String>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        background.setOpaque(false);

        form.setOpaque(false);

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

        stateCB.setBackground(new java.awt.Color(0, 0, 0, 0));
        stateCB.setEditable(true);
        stateCB.setPreferredSize(new java.awt.Dimension(350, 40));

        cityCB.setEditable(true);
        cityCB.setPreferredSize(new java.awt.Dimension(350, 40));

        districtCB.setBackground(new java.awt.Color(0, 0, 0, 0));
        districtCB.setEditable(true);
        districtCB.setPreferredSize(new java.awt.Dimension(350, 40));

        pinCodeCB.setEditable(true);
        pinCodeCB.setPreferredSize(new java.awt.Dimension(350, 40));

        javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(form);
        form.setLayout(formLayout);
        formLayout.setHorizontalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(titleBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(formLayout.createSequentialGroup()
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(formLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(stateLabel)
                            .addComponent(stateCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(cityCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cityLabel)
                                .addComponent(pinCodeLabel)
                                .addComponent(districtLabel)
                                .addComponent(districtCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(pinCodeCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addGap(30, 30, 30))
        );
        formLayout.setVerticalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(titleBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(stateLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(stateCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cityLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cityCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(districtLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(districtCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pinCodeLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pinCodeCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(24, Short.MAX_VALUE))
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
    private javax.swing.JComboBox<String> cityCB;
    private javax.swing.JLabel cityLabel;
    private javax.swing.JButton clearButton;
    private javax.swing.JButton closeButton;
    private javax.swing.JComboBox<String> districtCB;
    private javax.swing.JLabel districtLabel;
    private javax.swing.JPanel form;
    private javax.swing.JComboBox<String> pinCodeCB;
    private javax.swing.JLabel pinCodeLabel;
    private javax.swing.JButton saveButton;
    private javax.swing.JComboBox<String> stateCB;
    private javax.swing.JLabel stateLabel;
    private javax.swing.JPanel titleBackground;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
