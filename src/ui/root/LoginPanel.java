package ui.root;

import ui.views.DashboardPanel;
import dao.others.CredentialsDAO;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.labels.IconOnlyLabel;
import utility.custom_ui_components.buttons.ClearButton;
import utility.custom_ui_components.buttons.LoginButton;
import utility.custom_ui_components.buttons.ThemeToggleButton;
import utility.custom_ui_components.fields.RoundedPlaceholderPasswordField;
import utility.custom_ui_components.fields.RoundedPlaceholderTextField;
import data.session.GlobalSession;
import utility.helper.Helper;
import utility.others.Validator;
import utility.theme.ThemeManager;

public class LoginPanel extends javax.swing.JPanel {

    // Fetch form values
    private String username = null; // username is the persons email id
    private String password = null; // by default the password is the first name + year of birth

    public LoginPanel() {
        ThemeManager.updateTheme();
        initComponents();
        applyTheme();
    }

    // apply theme according to the mode
    private void applyTheme() {
        // Set background colors
        background.setBackground(ThemeManager.PRIMARY_BG);

        // set focus on form
        loginBox.setFocusable(true);

        // set logologoLabel.setIcon(new javax.swing.);
        String type = ThemeManager.IS_DARK_MODE ? "DARK" : "LIGHT";
        ((IconOnlyLabel) logoLabel).setIconPath("/assets/logo/CASE-SYNC-" + type + ".png");

        // Username Field
        ((RoundedPlaceholderTextField) usernameField).setPlaceholder("Enter username");
        ((RoundedPlaceholderTextField) usernameField).setLeftIconFromPath("user");

        // Password Field
        ((RoundedPlaceholderPasswordField) passwordField).setPlaceholder("Enter password");
        ((RoundedPlaceholderPasswordField) passwordField).setLeftIconFromPath("password");

    }

    // Fetch the input values from the UI -> called from loginButtonActionPerformed
    private void fetchFormValues() {
        username = usernameField.getText();
        password = passwordField.getText();
    }

    // Validates the form fields -> called from loginButtonActionPerformed
    private boolean validateFormValues() {
        if (!Validator.isUsernameValid(usernameField)) {
            return false; // Validates if username is empty
        }
        if (!Validator.isPasswordValid(passwordField)) {
            return false; // Validates if password is empty
        }
        return true;
    }

    // Login -> called when login button is called
    private void login() {
        if (!validateFormValues()) {
            return; // validates form is not empty
        }
        fetchFormValues(); // fetches the form values

        if (CredentialsDAO.isAdmin(username, password)) {
            GlobalSession.role = "Admin";
            GlobalSession.currentUser = CredentialsDAO.getAdminFullName(username);
            GlobalSession.currentUserImage = CredentialsDAO.getAdminPhoto(username);

            GlobalSession.currentPanelName = "Dashboard";
            GlobalSession.currentPanel = new DashboardPanel();

            MainPanel.mainPanel.insertPanel(new UserInterfacePanel());

        } else if (CredentialsDAO.isOfficer(username, password)) {
            GlobalSession.role = "Officer";
            GlobalSession.officerId = CredentialsDAO.getOfficerIdByEmail(username);
            GlobalSession.stationId = CredentialsDAO.getOfficerStationId(GlobalSession.officerId);

            GlobalSession.currentUser = CredentialsDAO.getOfficerFullName(GlobalSession.officerId);
            GlobalSession.currentUserImage = CredentialsDAO.getOfficerPhoto(GlobalSession.officerId);

            GlobalSession.currentPanelName = "Dashboard";
            GlobalSession.currentPanel = new DashboardPanel();

            MainPanel.mainPanel.insertPanel(new UserInterfacePanel());
        } else {
            clear();
            Helper.showError("Incorrect username or password!!");
        }
    }

    // Clear -> called when want to clear fields
    private void clear() {
        // clear field values
        usernameField.setText("");
        passwordField.setText("");

        // reset values to null
        username = null;
        password = null;

        // Restore placeholders
        ((RoundedPlaceholderTextField) usernameField).resetPlaceholder();
        ((RoundedPlaceholderPasswordField) passwordField).resetPlaceholder();
    }

    private void changeTheme() {
        ThemeManager.toggleTheme();

        // force button 
        ((LoginButton) loginButton).applyTheme();
        ((ClearButton) clearButton).applyTheme();
        ((ThemeToggleButton) changeTheme).applyTheme();

        applyTheme();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        loginBox = new CustomBackground();
        logoLabel = new IconOnlyLabel();
        loginButton = new LoginButton();
        clearButton = new ClearButton();
        usernameField = new RoundedPlaceholderTextField();
        passwordField = new RoundedPlaceholderPasswordField();
        changeTheme = new ThemeToggleButton();

        setLayout(new java.awt.BorderLayout());

        loginBox.setMaximumSize(new java.awt.Dimension(350, 450));
        loginBox.setMinimumSize(new java.awt.Dimension(350, 450));
        loginBox.setPreferredSize(new java.awt.Dimension(400, 550));

        loginButton.setMaximumSize(new java.awt.Dimension(348, 40));
        loginButton.setMinimumSize(new java.awt.Dimension(348, 40));
        loginButton.setPreferredSize(new java.awt.Dimension(348, 40));
        loginButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginButtonActionPerformed(evt);
            }
        });

        clearButton.setMinimumSize(new java.awt.Dimension(348, 40));
        clearButton.setPreferredSize(new java.awt.Dimension(348, 40));
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });

        usernameField.setMinimumSize(new java.awt.Dimension(68, 38));
        usernameField.setPreferredSize(new java.awt.Dimension(348, 38));

        passwordField.setPreferredSize(new java.awt.Dimension(348, 38));

        changeTheme.setMinimumSize(new java.awt.Dimension(348, 40));
        changeTheme.setPreferredSize(new java.awt.Dimension(348, 40));
        changeTheme.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                changeThemeActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout loginBoxLayout = new javax.swing.GroupLayout(loginBox);
        loginBox.setLayout(loginBoxLayout);
        loginBoxLayout.setHorizontalGroup(
            loginBoxLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loginBoxLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(loginBoxLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(clearButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(loginButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(passwordField, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(usernameField, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(changeTheme, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(logoLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(26, 26, 26))
        );
        loginBoxLayout.setVerticalGroup(
            loginBoxLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(loginBoxLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(logoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(usernameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(loginButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(changeTheme, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(backgroundLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(loginBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 550, Short.MAX_VALUE)
            .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(backgroundLayout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(loginBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        add(background, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void loginButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginButtonActionPerformed
        login();
    }//GEN-LAST:event_loginButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        clear();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void changeThemeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_changeThemeActionPerformed
        changeTheme();
    }//GEN-LAST:event_changeThemeActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JButton changeTheme;
    private javax.swing.JButton clearButton;
    private javax.swing.JPanel loginBox;
    private javax.swing.JButton loginButton;
    private javax.swing.JLabel logoLabel;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JTextField usernameField;
    // End of variables declaration//GEN-END:variables
}
