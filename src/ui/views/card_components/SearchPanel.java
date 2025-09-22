package ui.views.card_components;

import utility.custom_ui_components.buttons.AddButton;
import utility.custom_ui_components.fields.RoundedPlaceholderTextField;
import data.session.GlobalSession;
import ui.views.ViewPanel;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JButton;
import javax.swing.SwingUtilities;
import utility.custom_ui_components.buttons.ClearButton;
import utility.helper.ButtonDebounceHelper;
import utility.helper.DebounceHelper;
import utility.others.FormOpener;
import utility.helper.Helper;
import utility.theme.ThemeManager;

public class SearchPanel extends javax.swing.JPanel {

    private DebounceHelper debounceHelper;

    private String placeholder;
    private String currentPanel;

    // Constructor
    public SearchPanel() {
        initComponents();
        applyTheme();
        searchTextFieldDocumentListner();
    }

    private void applyTheme() {
        background.setBackground(ThemeManager.SMALL_COMPONENTS_BG);
        // Request focus once it's safe to do so
        SwingUtilities.invokeLater(() -> background.requestFocusInWindow());

        // searchbar
        setComponents();
        ((RoundedPlaceholderTextField) searchTextField).setPlaceholder(placeholder);
        ((RoundedPlaceholderTextField) searchTextField).setLeftIconFromPath("search");

        ButtonDebounceHelper.debounce(addButton, 500);
    }

    // Sets the components and placeholder text based on the current panel and user role
    private void setComponents() {
        currentPanel = GlobalSession.currentPanelName;

        switch (currentPanel.toLowerCase()) {
            case "officer" -> {
                placeholder = "Search officers by name or badge number...";
                ((AddButton) addButton).setText("Add Officer");
            }
            case "station" -> {
                placeholder = "Search station by name or phone or email or pin-code...";
                ((AddButton) addButton).setText("Add Station");
            }
            case "complaint" -> {
                placeholder = "Search complaint by topic or complainant name...";
                if (GlobalSession.role.equalsIgnoreCase("Officer")) {
                    ((AddButton) addButton).setText("Add Complaint");
                } else if (GlobalSession.role.equalsIgnoreCase("Admin")) {
                    addButton.setVisible(false);
                }
            }
            case "suspect" -> {
                placeholder = "Search suspect by name or complaint topic...";
                if (GlobalSession.role.equalsIgnoreCase("Officer")) {
                    ((AddButton) addButton).setText("Add Suspect");
                } else if (GlobalSession.role.equalsIgnoreCase("Admin")) {
                    addButton.setVisible(false);
                }
            }
            case "statement" -> {
                placeholder = "Search statement by witness name or complaint topic...";
                ((AddButton) addButton).setText("Add Statement");
            }
            case "evidence" -> {
                placeholder = "Search evidence by evidence title or complaint topic...";
                ((AddButton) addButton).setText("Add Evidence");
            }
            default -> {
                Helper.showError("Something went wrong!!!!");
            }
        }
    }

    // Handles the action of buttons based on their name
    private void setButtonActionListner(ActionEvent evt) {
        JButton btn = (JButton) evt.getSource();
        String buttonName = btn.getText();
        String type = "Add";
        // Define the action based on button name
        switch (buttonName.toLowerCase()) {
            case "add officer" -> {
                GlobalSession.officerPage = DisplayCardPanel.getCurrentPage();
                FormOpener.openOfficerForm(type);
            }
            case "add station" -> {
                GlobalSession.stationPage = DisplayCardPanel.getCurrentPage();
                FormOpener.openStationForm(type);
            }
            case "add complaint" -> {
                GlobalSession.complaintPage = DisplayCardPanel.getCurrentPage();
                FormOpener.openComplaintForm(type);
            }
            case "add suspect" -> {
                GlobalSession.suspectPage = DisplayCardPanel.getCurrentPage();
                FormOpener.openSuspectForm(type);
            }
            case "add statement" -> {
                GlobalSession.statementPage = DisplayCardPanel.getCurrentPage();
                FormOpener.openStatementForm(type);
            }
            case "add evidence" -> {
                GlobalSession.evidencePage = DisplayCardPanel.getCurrentPage();
                FormOpener.openEvidenceForm(type);
            }
            default -> {
                Helper.showError("Something went wrong!!");
            }
        }
    }

    // Loads session data based on the search input for the current panel
    private void loadSessionData(String search) {
        GlobalSession.searchQuery = search;
        ViewPanel.initDisplayCardPanel();
    }

    // Adds a key listener to the search text field to trigger search on key release
    private void searchTextFieldDocumentListner() {
        debounceHelper = new DebounceHelper(1200, e -> searchAction());

        searchTextField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                //searchAction();
                debounceHelper.reset();
            }
        });
    }

    // Triggers the search action based on the text entered in the search field
    private void searchAction() {
        String searchText = searchTextField.getText();
        loadSessionData(searchText);
    }

    private void clear(){
       searchTextField.setText("");
       searchAction();
       ((RoundedPlaceholderTextField) searchTextField).setPlaceholder(placeholder);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        searchTextField = new RoundedPlaceholderTextField();
        addButton = new AddButton();
        clearButton = new ClearButton();

        setPreferredSize(new java.awt.Dimension(1116, 72));
        setLayout(new java.awt.BorderLayout());

        searchTextField.setPreferredSize(new java.awt.Dimension(83, 40));

        addButton.setPreferredSize(new java.awt.Dimension(0, 40));
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });

        clearButton.setActionCommand("");
        clearButton.setPreferredSize(new java.awt.Dimension(100, 40));
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(searchTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 262, Short.MAX_VALUE)
                .addComponent(addButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(addButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(searchTextField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(clearButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(16, 16, 16))
        );

        add(background, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed

        setButtonActionListner(evt);
    }//GEN-LAST:event_addButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        clear();
    }//GEN-LAST:event_clearButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JPanel background;
    private javax.swing.JButton clearButton;
    private javax.swing.JTextField searchTextField;
    // End of variables declaration//GEN-END:variables
}
