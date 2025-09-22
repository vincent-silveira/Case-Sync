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
import dao.base.edit.OfficerUpdateDAO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import data.session.OfficerSession;
import utility.helper.AnimatedFormHelper;
import utility.helper.Helper;
import utility.UserInterfaceHelper;
import utility.database.DateUtil;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class DateSelectorPopup extends javax.swing.JDialog {

    private final String fieldName;
    private final String formType;
    private String data;

    List<String> days;
    List<String> monthNames;
    List<String> years;

    private String selectedDay;
    private String selectedMonth;
    private String selectedYear;

    public DateSelectorPopup(java.awt.Frame parent, boolean modal, String fieldName, String formType) {
        super(parent, modal);

        this.fieldName = fieldName;
        this.formType = formType;

        setUndecorated(true);
        SwingUtilities.invokeLater(() -> {
            UserInterfaceHelper.setFullScreen(this);
        });

        initComponents();
        applyTheme();
        initCustomDateChoser();
        putValues();
    }

    // function to apply colors and set values for labels
    private void applyTheme() {

        this.setBackground(ThemeManager.TRANSPARENT_BG);
        UserInterfaceHelper.applyBackgroundForFromFields((CustomBackground) form, background);

        // title
        titleBackground.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.INNER_DIALOG_BORDER));
        UserInterfaceHelper.applyBoldLabel(titleLabel, formType + " " + fieldName, 24, LabelColors.SOLID_LABEL_COLOR);

        // label
        UserInterfaceHelper.applyBoldLabel(dayLabel, "Day", 16, LabelColors.PRIMARY_LABEL_COLOR);
        UserInterfaceHelper.applyBoldLabel(monthLabel, "Month", 16, LabelColors.PRIMARY_LABEL_COLOR);
        UserInterfaceHelper.applyBoldLabel(yearLabel, "Year", 16, LabelColors.PRIMARY_LABEL_COLOR);
    }

    // function to set date choosing feature
    private void initCustomDateChoser() {
        int monthDays = 31;

        // put dates
        days = new ArrayList<>();
        for (int i = 0; i < monthDays; i++) {
            days.add(Integer.toString(i + 1));
        }

        // put months 
        monthNames = new ArrayList<>(Arrays.asList(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
        ));

        // put years
        years = new ArrayList<>();
        Calendar calender = Calendar.getInstance();
        int currentYear = calender.get(Calendar.YEAR);
        for (int i = currentYear; i >= currentYear - 100; i--) {
            years.add(Integer.toString(i));
        }

        // Populate dayComboBox 
        EventList<String> dayList = GlazedLists.eventList(days);
        AutoCompleteSupport.install(dayCB, dayList);

        // Populate monthComboBox 
        EventList<String> monthList = GlazedLists.eventList(monthNames);
        AutoCompleteSupport.install(monthCB, monthList);

        // Populate yearComboBox 
        EventList<String> yearList = GlazedLists.eventList(years);
        AutoCompleteSupport.install(yearCB, yearList);

    }

    // function to set value of data
    private void setDataValue() {
        // set data value 
        if (fieldName.equalsIgnoreCase("Date of Joining")) {
            data = OfficerSession.dateOfJoining;
        }
    }

    // function to put values
    private void putValues() {

        setDataValue();

        if (data == null) {
            return;
        }
        String[] dateParts = data.split("-");

        Integer day = Integer.valueOf(dateParts[0]);
        String month = dateParts[1];
        Integer year = Integer.valueOf(dateParts[2]);

        if (day == null) {
            dayCB.setSelectedIndex(-1);
        } else {
            dayCB.setSelectedItem(day);
        }
        if (month == null || month.isEmpty()) {
            monthCB.setSelectedIndex(-1);
        } else {
            monthCB.setSelectedItem(month);
        }

        if (year == null) {
            yearCB.setSelectedIndex(-1);
        } else {
            yearCB.setSelectedItem(year);
        }
    }

    // function that checks values are not empty and are in proper format
    private boolean validateValues() {
        selectedDay = String.valueOf(dayCB.getSelectedItem());
        selectedMonth = String.valueOf(monthCB.getSelectedItem());
        selectedYear = String.valueOf(yearCB.getSelectedItem());

        // Validate Day
        if (selectedDay == null || !days.contains(selectedDay)) {
            Helper.showError("Invalid Day");
            dayCB.setSelectedIndex(-1);
            putValues();
            return false;
        } // Validate Month
        else if (selectedMonth == null || !monthNames.contains(selectedMonth)) {
            Helper.showError("Invalid Month");
            monthCB.setSelectedIndex(-1);
            putValues();
            return false;
        } // Validate Year (numeric check)
        else if (selectedYear == null || !years.contains(selectedYear)) {
            yearCB.setSelectedIndex(-1);
            Helper.showError("Invalid Year");
            putValues();
            return false;
        }
        // Check if the selected day is valid for the selected month and year (Leap Year check)
        int dayInt = Integer.parseInt(selectedDay);
        int monthInt = monthNames.indexOf(selectedMonth) + 1; // Month index starts from 1 (January)
        int yearInt = Integer.parseInt(selectedYear);

        // Days in month for standard and leap years
        int[] daysInMonth = {
            31, // January
            (isLeapYear(yearInt) ? 29 : 28), // February
            31, // March
            30, // April
            31, // May
            30, // June
            31, // July
            31, // August
            30, // September
            31, // October
            30, // November
            31 // December
        };

        // Validate if the selected day is valid for the given month and year
        if (dayInt < 1 || dayInt > daysInMonth[monthInt - 1]) {
            Helper.showError("Invalid Day for the selected Month/Year");
            dayCB.setSelectedIndex(-1);
            putValues();
            return false;
        }

        //String dateData = selectedDay + "-" + selectedMonth + "-" + selectedYear;
        // DateUtil.
            
        return true;
    }

    // Helper method to check for leap year
    private boolean isLeapYear(int year) {
        // Leap year is divisible by 4, but not divisible by 100, unless divisible by 400
        return (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0));
    }

    // function that save data to the session
    private void saveSessionData() {
        // set session value 
        if (fieldName.equalsIgnoreCase("Date of Joining")) {
            OfficerSession.dateOfJoining = data;
        }
    }

    // function for edit
    private boolean edit() {
        if (fieldName.equalsIgnoreCase("Date of Joining")) {
            return OfficerUpdateDAO.updateJoiningDate(OfficerSession.officerId, data);
        }
        return false;
    }

    // Save Button Action
    private void save() {
        if (!validateValues()) {
            return;
        }

        data = selectedDay + "-" + selectedMonth + "-" + selectedYear;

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
        dayCB.setSelectedIndex(-1);
        monthCB.setSelectedIndex(-1);
        yearCB.setSelectedIndex(-1);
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
        saveButton = new SaveButton();
        clearButton = new ClearButton();
        dayCB = new CustomComboBox<String>();
        monthCB = new CustomComboBox<String>();
        yearCB = new CustomComboBox<String>();
        dayLabel = new BoldLabel();
        monthLabel = new BoldLabel();
        yearLabel = new BoldLabel();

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

        dayCB.setEditable(true);
        dayCB.setMinimumSize(new java.awt.Dimension(76, 40));
        dayCB.setPreferredSize(new java.awt.Dimension(100, 40));

        monthCB.setEditable(true);
        monthCB.setMinimumSize(new java.awt.Dimension(76, 40));
        monthCB.setPreferredSize(new java.awt.Dimension(180, 40));

        yearCB.setEditable(true);
        yearCB.setPreferredSize(new java.awt.Dimension(120, 40));

        yearLabel.setText(null);

        javax.swing.GroupLayout formLayout = new javax.swing.GroupLayout(form);
        form.setLayout(formLayout);
        formLayout.setHorizontalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLayout.createSequentialGroup()
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(formLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dayLabel)
                            .addComponent(dayCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(formLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(monthCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(formLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(monthLabel)))
                        .addGap(18, 18, 18)
                        .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(yearLabel)
                            .addComponent(yearCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, formLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30))
            .addComponent(titleBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        formLayout.setVerticalGroup(
            formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(formLayout.createSequentialGroup()
                .addComponent(titleBackground, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dayLabel)
                    .addComponent(monthLabel)
                    .addComponent(yearLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(dayCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(monthCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(yearCB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(formLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 560, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(backgroundLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(form, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(backgroundLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(form, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        getContentPane().add(background, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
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
    private javax.swing.JButton clearButton;
    private javax.swing.JButton closeButton;
    private javax.swing.JComboBox<String> dayCB;
    private javax.swing.JLabel dayLabel;
    private javax.swing.JPanel form;
    private javax.swing.JComboBox<String> monthCB;
    private javax.swing.JLabel monthLabel;
    private javax.swing.JButton saveButton;
    private javax.swing.JPanel titleBackground;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JComboBox<String> yearCB;
    private javax.swing.JLabel yearLabel;
    // End of variables declaration//GEN-END:variables
}
