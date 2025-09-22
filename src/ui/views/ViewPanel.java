package ui.views;

import ui.views.card_components.CardBuilder;
import data.session.GlobalSession;
import ui.views.card_components.DisplayCardPanel;
import ui.views.card_components.SearchPanel;
import ui.views.card_components.cards.ComplaintCard;
import ui.views.card_components.cards.EvidenceCard;
import ui.views.card_components.cards.OfficerCard;
import ui.views.card_components.cards.StatementCard;
import ui.views.card_components.cards.StationCard;
import ui.views.card_components.cards.SuspectCard;
import dao.fetch.FetchCardValuesDAO;
import java.util.List;

public class ViewPanel extends javax.swing.JPanel {

    public ViewPanel() {
        initComponents();
        initSearchPanel();
        initDisplayCardPanel();
    }

    private static <T> void addDisplayPanel(List<T> dataList, CardBuilder<T> cardCreator, String panelName) {
        DisplayCardPanel<T> displayPanel = new DisplayCardPanel<>(dataList, cardCreator, panelName);
        displayCardsPanel.add(displayPanel);
        displayPanel.setCurrentPage(GlobalSession.getPage(panelName));
    }

    private void initSearchPanel() {
        searchPanel.add(new SearchPanel());
    }

    public static void initDisplayCardPanel() {

        String panel = GlobalSession.currentPanelName;
        String role = GlobalSession.role;
        boolean isAdmin = role.equalsIgnoreCase("Admin");
        boolean isOfficer = role.equalsIgnoreCase("Officer");

        if (displayCardsPanel != null) {
            displayCardsPanel.removeAll();
        }

        // Define card creation logic based on panel name
        switch (panel.toLowerCase()) {

            case "officer" -> {
                if (isAdmin) {
                    addDisplayPanel(FetchCardValuesDAO.getFilteredOfficers(), OfficerCard::new, "Officer");
                }
            }
            case "station" -> {
                if (isAdmin) {
                    addDisplayPanel(FetchCardValuesDAO.getFilteredStations(), StationCard::new, "Station");
                }
            }
            case "complaint" ->
                addDisplayPanel(FetchCardValuesDAO.getFilteredComplaints(), ComplaintCard::new, "Complaint");
            case "suspect" ->
                addDisplayPanel(FetchCardValuesDAO.getFilteredSuspects(), SuspectCard::new, "Suspect");
            case "statement" -> {
                if (isOfficer) {
                    addDisplayPanel(FetchCardValuesDAO.getFilteredStatements(), StatementCard::new, "Statement");
                }
            }
            case "evidence" -> {
                if (isOfficer) {
                    addDisplayPanel(FetchCardValuesDAO.getFilteredEvidence(), EvidenceCard::new, "Evidence");
                }
            }
            default -> {
            }
        }
        displayCardsPanel.revalidate();
        displayCardsPanel.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        searchPanel = new javax.swing.JPanel();
        displayCardsPanel = new javax.swing.JPanel();

        setOpaque(false);

        searchPanel.setOpaque(false);
        searchPanel.setLayout(new java.awt.BorderLayout());

        displayCardsPanel.setOpaque(false);
        displayCardsPanel.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(displayCardsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(searchPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(searchPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(displayCardsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private static javax.swing.JPanel displayCardsPanel;
    private javax.swing.JPanel searchPanel;
    // End of variables declaration//GEN-END:variables
}
