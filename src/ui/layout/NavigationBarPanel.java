package ui.layout;

import ui.views.SettingPanel;
import ui.views.DashboardPanel;
import ui.views.ViewPanel;
import ui.root.LoginPanel;
import utility.custom_ui_components.buttons.LogoutButton;
import utility.custom_ui_components.buttons.NavigationBarButton;
import utility.custom_ui_components.labels.IconOnlyLabel;
import ui.root.MainPanel;
import data.session.GlobalSession;
import ui.root.UserInterfacePanel;

import utility.theme.ThemeManager;

public class NavigationBarPanel extends javax.swing.JPanel {

    public static NavigationBarButton selectedButton = null;

    public NavigationBarPanel() {
        initComponents();
        setButtons();
        applyTheme();
    }

    private void applyTheme() {
        background.setBackground(ThemeManager.NAV_BAR_BG);
        ((IconOnlyLabel) logo).setIconPath("/assets/logo/og-logo.png");
    }

    // set buttons for dashboard
    private void setButtons() {
        if (GlobalSession.role.equalsIgnoreCase("Admin")) {
            ((NavigationBarButton) button1).setTextAndIcon("Dashboard", "dashboard-logo");
            ((NavigationBarButton) button2).setTextAndIcon("Officers", "officer-logo");
            ((NavigationBarButton) button3).setTextAndIcon("Stations", "station-logo");
            ((NavigationBarButton) button4).setTextAndIcon("Complaints", "complaint-logo");
            ((NavigationBarButton) button5).setTextAndIcon("Suspects", "suspect-logo");

            button1.addActionListener(e -> handleNavigation("admin-dashboard"));
            button2.addActionListener(e -> handleNavigation("admin-officers"));
            button3.addActionListener(e -> handleNavigation("admin-stations"));
            button4.addActionListener(e -> handleNavigation("admin-complaints"));
            button5.addActionListener(e -> handleNavigation("admin-suspects"));

        } else if (GlobalSession.role.equalsIgnoreCase("Officer")) {
            ((NavigationBarButton) button1).setTextAndIcon("Dashboard", "dashboard-logo");
            ((NavigationBarButton) button2).setTextAndIcon("Complaints", "complaint-logo");
            ((NavigationBarButton) button3).setTextAndIcon("Suspects", "suspect-logo");
            ((NavigationBarButton) button4).setTextAndIcon("Statements", "statement-logo");
            ((NavigationBarButton) button5).setTextAndIcon("Evidences", "evidence-logo");

            button1.addActionListener(e -> handleNavigation("officer-dashboard"));
            button2.addActionListener(e -> handleNavigation("officer-complaints"));
            button3.addActionListener(e -> handleNavigation("officer-suspects"));
            button4.addActionListener(e -> handleNavigation("officer-statements"));
            button5.addActionListener(e -> handleNavigation("officer-evidence"));
        }

        settingsBtn.addActionListener(e -> handleNavigation("settings"));
        logoutBtn.addActionListener(e -> handleNavigation("logout"));
        if (GlobalSession.currentPanelName.equalsIgnoreCase("Dashboard")) {
            ((NavigationBarButton) button1).setSelected();
        } else if (GlobalSession.currentPanelName.equalsIgnoreCase("Settings")) {
            handleNavigation("settings");
        } else if (GlobalSession.currentPanelName.equalsIgnoreCase("Complaint")) {
            handleNavigation("admin-complaints");
        } else if (GlobalSession.currentPanelName.equalsIgnoreCase("Suspect")) {
            handleNavigation("admin-suspects");
        }

        revalidate();
        repaint();
    }

    private void handleNavigation(String screen) {
        boolean isAdmin = GlobalSession.role.equalsIgnoreCase("Admin");
        GlobalSession.resetSearchQuery();
        clearSelection();
        // Handle logout and settings separately
        switch (screen) {
            case "settings" -> {
                ((NavigationBarButton) settingsBtn).setSelected();
                GlobalSession.currentPanelName = "Settings";
                System.out.println(GlobalSession.currentPanelName );
                GlobalSession.currentPanel = new SettingPanel();
                UserInterfacePanel.loadTitlePanel();
                UserInterfacePanel.loadContentPanel();
                return; // Exit early
            }
            case "logout" -> {
                GlobalSession.clearGlobalSession();
                GlobalSession.resetPages();
                MainPanel.mainPanel.insertPanel(new LoginPanel());
                return; // Exit early
            }
        }

        // Handle navigation based on user role and screen
        String panelName = null;

        switch (screen) {
            case "admin-dashboard", "officer-dashboard" -> {
                panelName = "Dashboard";
                selectedButton = (NavigationBarButton) button1;
            }
            case "admin-officers", "officer-complaints" -> {
                panelName = isAdmin ? "Officer" : "Complaint";
                selectedButton = (NavigationBarButton) button2;
            }
            case "admin-stations", "officer-suspects" -> {
                panelName = isAdmin ? "Station" : "Suspect";
                selectedButton = (NavigationBarButton) button3;
            }
            case "admin-complaints", "officer-statements" -> {
                panelName = isAdmin ? "Complaint" : "Statement";
                selectedButton = (NavigationBarButton) button4;
            }
            case "admin-suspects", "officer-evidence" -> {
                panelName = isAdmin ? "Suspect" : "Evidence";
                selectedButton = (NavigationBarButton) button5;
            }
        }

        if (panelName != null && selectedButton != null) {
            GlobalSession.resetPages();
            GlobalSession.resetSearchQuery();
            selectedButton.setSelected();
            GlobalSession.currentPanelName = panelName;
            TitlePanel.applyTheme();
            if (panelName.equalsIgnoreCase("Dashboard")) {
                GlobalSession.currentPanel = new DashboardPanel();
            } else {
                GlobalSession.currentPanel = new ViewPanel();
            }

            UserInterfacePanel.loadContentPanel();
        }
    }

    private void clearSelection() {
        ((NavigationBarButton) button1).setUnselected();
        ((NavigationBarButton) button2).setUnselected();
        ((NavigationBarButton) button3).setUnselected();
        ((NavigationBarButton) button4).setUnselected();
        ((NavigationBarButton) button5).setUnselected();
        ((NavigationBarButton) settingsBtn).setUnselected();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        logo = new IconOnlyLabel();
        button1 = new NavigationBarButton();
        button2 = new NavigationBarButton();
        button3 = new NavigationBarButton();
        button4 = new NavigationBarButton();
        button5 = new NavigationBarButton();
        logoutBtn = new LogoutButton();
        settingsBtn = new NavigationBarButton("Settings", "settings-logo");

        setMaximumSize(new java.awt.Dimension(250, 2147483647));
        setMinimumSize(new java.awt.Dimension(250, 768));
        setPreferredSize(new java.awt.Dimension(250, 768));
        setLayout(new java.awt.BorderLayout());

        background.setMaximumSize(new java.awt.Dimension(250, 32767));
        background.setMinimumSize(new java.awt.Dimension(250, 768));
        background.setPreferredSize(new java.awt.Dimension(250, 768));

        logo.setPreferredSize(new java.awt.Dimension(0, 90));

        button1.setPreferredSize(new java.awt.Dimension(200, 40));

        button2.setPreferredSize(new java.awt.Dimension(200, 40));

        button3.setPreferredSize(new java.awt.Dimension(200, 40));

        button4.setPreferredSize(new java.awt.Dimension(200, 40));

        button5.setPreferredSize(new java.awt.Dimension(200, 40));

        logoutBtn.setPreferredSize(new java.awt.Dimension(200, 40));

        settingsBtn.setPreferredSize(new java.awt.Dimension(200, 40));

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(logo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(button2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(logoutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(settingsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(button1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(button2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(button3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(button4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(button5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 188, Short.MAX_VALUE)
                .addComponent(settingsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(logoutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50))
        );

        add(background, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JButton button1;
    private javax.swing.JButton button2;
    private javax.swing.JButton button3;
    private javax.swing.JButton button4;
    private javax.swing.JButton button5;
    private javax.swing.JLabel logo;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JButton settingsBtn;
    // End of variables declaration//GEN-END:variables
}
