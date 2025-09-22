package ui.views;

import static com.sun.java.accessibility.util.AWTEventMonitor.addWindowListener;
import dao.others.DashboardDAO;
import utility.theme.colors.DashboardCardColor;
import utility.custom_ui_components.buttons.DashboardButton;
import utility.custom_ui_components.labels.BoldLabel;
import utility.theme.colors.LabelColors;
import data.session.GlobalSession;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.JPanel;
import javax.swing.Timer;
import ui.views.dashboard.ComplaintTrendChart;
import ui.views.dashboard.CustomCard;
import ui.views.dashboard.OfficerEmploymentChartPanel;
import ui.views.dashboard.OfficerFiledComplaintsBarChartPanel;
import utility.custom_ui_components.background.CustomBackground;
import utility.others.FormOpener;

public class DashboardPanel extends javax.swing.JPanel {

    private Timer refreshTimer;
    private boolean stop;

    private final List<String> titles = new ArrayList<>();
    private List<String> values = new ArrayList<>();
    private final List<String> icons = new ArrayList<>();
    private final List<Color> bgColor = new ArrayList<>();

    public DashboardPanel() {
        initComponents();
        initCardHolderPanel();

        initCharts();

        initButtonHolderPanel();
        startAutoRefresh();
    }

    // cards
    private void initCardHolderPanel() {
        fetchCardValues();
        setCardValues();
    }

    private void fetchCardValues() {
        bgColor.addAll(Arrays.asList(DashboardCardColor.CARD_1_BG,
            DashboardCardColor.CARD_2_BG,
            DashboardCardColor.CARD_3_BG,
            DashboardCardColor.CARD_4_BG
        ));

        if (GlobalSession.role == null) {
            stop = true;
            return;
        }

        if (GlobalSession.role.equalsIgnoreCase("Admin")) {
            titles.addAll(Arrays.asList(
                "Total Officers",
                "Total Stations",
                "Total Complaints",
                "Total Suspects"
            ));
            values = DashboardDAO.getAdminDashboardCounts();
            icons.addAll(Arrays.asList(
                "total-officers",
                "total-stations",
                "total-complaints",
                "total-suspects"
            ));

        } else if (GlobalSession.role.equalsIgnoreCase("Officer")) {
            titles.addAll(Arrays.asList(
                "Total Complaints",
                "Total Suspects",
                "Total Statements",
                "Total Evidences"
            ));
            values = DashboardDAO.getOfficerDashboardCounts();
            icons.addAll(Arrays.asList(
                "total-complaints",
                "total-suspects",
                "total-statements",
                "total-evidence"
            ));
        }
    }

    private void setCardValues() {
        JPanel cards[] = {dashboardCard1, dashboardCard2, dashboardCard3, dashboardCard4};
        int i = 0;
        for (JPanel card : cards) {
            card.add(new CustomCard(titles.get(i), values.get(i), icons.get(i), bgColor.get(i), DashboardCardColor.BORDER));
            i++;
        }
    }

    // set charts
    private void initCharts() {
        if (GlobalSession.role.equalsIgnoreCase("Admin")) {
            ((BoldLabel) chartLabel1).setTextContent("Officer Trend");
            ((BoldLabel) chartLabel1).setFontSize(18);
            ((BoldLabel) chartLabel1).setFontColor(LabelColors.SOLID_LABEL_COLOR);

            chartHolder1.add(new OfficerEmploymentChartPanel());
        } else if (GlobalSession.role.equalsIgnoreCase("Officer")) {
            ((BoldLabel) chartLabel1).setTextContent("Filed Complaints");
            ((BoldLabel) chartLabel1).setFontSize(18);
            ((BoldLabel) chartLabel1).setFontColor(LabelColors.SOLID_LABEL_COLOR);

            chartHolder1.add(new OfficerFiledComplaintsBarChartPanel());
        }

        ((BoldLabel) chartLabel2).setTextContent("Complaint Trend");
        ((BoldLabel) chartLabel2).setFontSize(18);
        ((BoldLabel) chartLabel2).setFontColor(LabelColors.SOLID_LABEL_COLOR);

        chartHolder2.add(new ComplaintTrendChart());
    }

    // buttons
    private void initButtonHolderPanel() {
        String type = "Add";
        if (GlobalSession.role.equalsIgnoreCase("Admin")) {
            ((DashboardButton) button1).setTextAndIcon("Add New Officer", "add-officer");
            button1.addActionListener(e -> FormOpener.openOfficerForm(type));

            ((DashboardButton) button2).setTextAndIcon("Add New Station", "add-station");
            button2.addActionListener(e -> FormOpener.openStationForm(type));

            ((DashboardButton) button3).setTextAndIcon("View Complaints", "view-complaints");
            button3.addActionListener(e -> FormOpener.openComplaintsPanel());

            ((DashboardButton) button4).setTextAndIcon("View Suspects", "view-suspects");
            button4.addActionListener(e -> FormOpener.openSuspectsPanel());

        } else if (GlobalSession.role.equalsIgnoreCase("Officer")) {
            ((DashboardButton) button1).setTextAndIcon("File Complaint", "file-complaint");
            button1.addActionListener(e -> FormOpener.openComplaintForm(type));

            ((DashboardButton) button2).setTextAndIcon("Add Suspect", "add-suspect");
            button2.addActionListener(e -> FormOpener.openSuspectForm(type));

            ((DashboardButton) button3).setTextAndIcon("Add Statement", "add-statement");
            button3.addActionListener(e -> FormOpener.openStatementForm(type));

            ((DashboardButton) button4).setTextAndIcon("Add Evidence", "add-evidence");
            button4.addActionListener(e -> FormOpener.openEvidenceForm(type));
        }

        ((DashboardButton) button5).setTextAndIcon("Settings", "settings");
        button5.addActionListener(e -> FormOpener.openSettingsPanel());
    }

    // Start refreshing every 30 seconds (30000 milliseconds)
    private void startAutoRefresh() {
        refreshTimer = new Timer(300, e -> refreshDashboard());
        refreshTimer.start();
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                // Stop the timer when the window is closing
                if (refreshTimer != null) {
                    refreshTimer.stop();  // Stop the timer
                }
            }
        });
    }

    // Refresh method
    private void refreshDashboard() {

        // Clear old cards
        dashboardCard1.removeAll();
        dashboardCard2.removeAll();
        dashboardCard3.removeAll();
        dashboardCard4.removeAll();

        titles.clear();
        values.clear();
        icons.clear();
        bgColor.clear();

        // Re-fetch and re-draw
        fetchCardValues();
        if (stop == true) {
            refreshTimer.stop();
            return;
        }
        setCardValues();

        // Clear and re-add charts too if you want
        chartHolder1.removeAll();
        chartHolder2.removeAll();
        initCharts();

        // Repaint and revalidate so the panel updates instantly
        dashboardCard1.revalidate();
        dashboardCard1.repaint();
        dashboardCard2.revalidate();
        dashboardCard2.repaint();
        dashboardCard3.revalidate();
        dashboardCard3.repaint();
        dashboardCard4.revalidate();
        dashboardCard4.repaint();

        chartHolder1.revalidate();
        chartHolder1.repaint();
        chartHolder2.revalidate();
        chartHolder2.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        cardHolderPanel = new javax.swing.JPanel();
        dashboardCard1 = new javax.swing.JPanel();
        dashboardCard2 = new javax.swing.JPanel();
        dashboardCard3 = new javax.swing.JPanel();
        dashboardCard4 = new javax.swing.JPanel();
        chartPanel1 = new CustomBackground();
        chartLabel1 = new BoldLabel();
        chartHolder1 = new javax.swing.JPanel();
        chartPanel2 = new CustomBackground();
        chartLabel2 = new BoldLabel();
        chartHolder2 = new javax.swing.JPanel();
        buttonHolderPanel = new javax.swing.JPanel();
        button1 = new DashboardButton();
        button2 = new DashboardButton();
        button3 = new DashboardButton();
        button4 = new DashboardButton();
        button5 = new DashboardButton();

        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(1116, 800));

        cardHolderPanel.setOpaque(false);
        cardHolderPanel.setPreferredSize(new java.awt.Dimension(1116, 194));

        dashboardCard1.setMaximumSize(new java.awt.Dimension(300, 134));
        dashboardCard1.setMinimumSize(new java.awt.Dimension(300, 134));
        dashboardCard1.setOpaque(false);
        dashboardCard1.setPreferredSize(new java.awt.Dimension(300, 134));
        dashboardCard1.setLayout(new java.awt.BorderLayout());

        dashboardCard2.setMaximumSize(new java.awt.Dimension(300, 134));
        dashboardCard2.setMinimumSize(new java.awt.Dimension(300, 134));
        dashboardCard2.setOpaque(false);
        dashboardCard2.setPreferredSize(new java.awt.Dimension(300, 134));
        dashboardCard2.setLayout(new java.awt.BorderLayout());

        dashboardCard3.setMaximumSize(new java.awt.Dimension(300, 134));
        dashboardCard3.setMinimumSize(new java.awt.Dimension(300, 134));
        dashboardCard3.setOpaque(false);
        dashboardCard3.setPreferredSize(new java.awt.Dimension(300, 134));
        dashboardCard3.setLayout(new java.awt.BorderLayout());

        dashboardCard4.setMaximumSize(new java.awt.Dimension(300, 134));
        dashboardCard4.setMinimumSize(new java.awt.Dimension(300, 134));
        dashboardCard4.setOpaque(false);
        dashboardCard4.setPreferredSize(new java.awt.Dimension(300, 134));
        dashboardCard4.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout cardHolderPanelLayout = new javax.swing.GroupLayout(cardHolderPanel);
        cardHolderPanel.setLayout(cardHolderPanelLayout);
        cardHolderPanelLayout.setHorizontalGroup(
            cardHolderPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardHolderPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(dashboardCard1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(25, 25, 25)
                .addComponent(dashboardCard2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(25, 25, 25)
                .addComponent(dashboardCard3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(25, 25, 25)
                .addComponent(dashboardCard4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        cardHolderPanelLayout.setVerticalGroup(
            cardHolderPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(cardHolderPanelLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(cardHolderPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(dashboardCard4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dashboardCard3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dashboardCard2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dashboardCard1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );

        chartPanel1.setPreferredSize(new java.awt.Dimension(500, 364));

        chartHolder1.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout chartPanel1Layout = new javax.swing.GroupLayout(chartPanel1);
        chartPanel1.setLayout(chartPanel1Layout);
        chartPanel1Layout.setHorizontalGroup(
            chartPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(chartPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(chartPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(chartLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chartHolder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        chartPanel1Layout.setVerticalGroup(
            chartPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(chartPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(chartLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(chartHolder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );

        chartPanel2.setPreferredSize(new java.awt.Dimension(500, 364));

        chartHolder2.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout chartPanel2Layout = new javax.swing.GroupLayout(chartPanel2);
        chartPanel2.setLayout(chartPanel2Layout);
        chartPanel2Layout.setHorizontalGroup(
            chartPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(chartPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(chartPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(chartHolder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(chartLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );
        chartPanel2Layout.setVerticalGroup(
            chartPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(chartPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(chartLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addComponent(chartHolder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );

        buttonHolderPanel.setOpaque(false);
        buttonHolderPanel.setPreferredSize(new java.awt.Dimension(1200, 170));

        button1.setMinimumSize(new java.awt.Dimension(220, 100));
        button1.setPreferredSize(new java.awt.Dimension(220, 100));

        button2.setMinimumSize(new java.awt.Dimension(220, 100));
        button2.setPreferredSize(new java.awt.Dimension(220, 100));

        button3.setMinimumSize(new java.awt.Dimension(220, 100));
        button3.setPreferredSize(new java.awt.Dimension(220, 100));

        button4.setMinimumSize(new java.awt.Dimension(220, 100));
        button4.setPreferredSize(new java.awt.Dimension(220, 100));

        button5.setMinimumSize(new java.awt.Dimension(220, 100));
        button5.setPreferredSize(new java.awt.Dimension(220, 100));

        javax.swing.GroupLayout buttonHolderPanelLayout = new javax.swing.GroupLayout(buttonHolderPanel);
        buttonHolderPanel.setLayout(buttonHolderPanelLayout);
        buttonHolderPanelLayout.setHorizontalGroup(
            buttonHolderPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(buttonHolderPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(button1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(25, 25, 25)
                .addComponent(button2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(25, 25, 25)
                .addComponent(button3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(25, 25, 25)
                .addComponent(button4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(25, 25, 25)
                .addComponent(button5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        buttonHolderPanelLayout.setVerticalGroup(
            buttonHolderPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, buttonHolderPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(buttonHolderPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(button3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(cardHolderPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1287, Short.MAX_VALUE)
            .addComponent(buttonHolderPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1287, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(chartPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 621, Short.MAX_VALUE)
                .addGap(40, 40, 40)
                .addComponent(chartPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 611, Short.MAX_VALUE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(cardHolderPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 10, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(chartPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 381, Short.MAX_VALUE)
                    .addComponent(chartPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 381, Short.MAX_VALUE))
                .addGap(0, 1, Short.MAX_VALUE)
                .addComponent(buttonHolderPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton button1;
    private javax.swing.JButton button2;
    private javax.swing.JButton button3;
    private javax.swing.JButton button4;
    private javax.swing.JButton button5;
    private javax.swing.JPanel buttonHolderPanel;
    private javax.swing.JPanel cardHolderPanel;
    private javax.swing.JPanel chartHolder1;
    private javax.swing.JPanel chartHolder2;
    private javax.swing.JLabel chartLabel1;
    private javax.swing.JLabel chartLabel2;
    private javax.swing.JPanel chartPanel1;
    private javax.swing.JPanel chartPanel2;
    private javax.swing.JPanel dashboardCard1;
    private javax.swing.JPanel dashboardCard2;
    private javax.swing.JPanel dashboardCard3;
    private javax.swing.JPanel dashboardCard4;
    // End of variables declaration//GEN-END:variables
}
