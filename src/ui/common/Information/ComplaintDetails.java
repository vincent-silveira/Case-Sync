
package ui.common.Information;

import dao.fetch.FetchCardValuesDAO;
import data.model.Evidence;
import data.model.Statement;
import data.model.Suspect;
import data.session.GlobalSession;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.List;
import javax.swing.BorderFactory;
import ui.views.card_components.cards.ComplaintCard;
import ui.views.card_components.cards.EvidenceCard;
import ui.views.card_components.cards.StatementCard;
import ui.views.card_components.cards.SuspectCard;
import utility.UserInterfaceHelper;
import utility.custom_ui_components.background.CustomBackground;
import utility.custom_ui_components.labels.BoldLabel;
import utility.theme.ThemeManager;
import utility.theme.colors.LabelColors;

public class ComplaintDetails extends javax.swing.JDialog {

    Integer complaintId;

    public ComplaintDetails(CustomBackground parent, boolean modal, Integer complaintId) {
        this.complaintId = complaintId;
        
        GlobalSession.isViewingComplaints = true;
        setUndecorated(false);
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setMinimumSize(screenSize);
        setLocation(0, 0);
        initComponents();
        applyTheme();
        setComplaintCardInfromation();
        loadSuspectList();
        loadEvidenceList();
        loadStatementList();
    }
    private void applyTheme() {
       ((CustomBackground) viewSuspectCardsHolder).setCustomBackground(ThemeManager.PRIMARY_BG,ThemeManager.BORDER_COLOR);
       ((CustomBackground) viewStatementCardsHolder).setCustomBackground(ThemeManager.PRIMARY_BG,ThemeManager.BORDER_COLOR);
       ((CustomBackground) viewEvidenceCardsHolder).setCustomBackground(ThemeManager.PRIMARY_BG,ThemeManager.BORDER_COLOR);
       
       
        UserInterfaceHelper.applyBoldLabel(suspectLabel, "Suspects", 24, LabelColors.SOLID_LABEL_COLOR);
         suspectTileHolder.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.BORDER_COLOR));
         
         UserInterfaceHelper.applyBoldLabel(evidenceLabel, "Evidences", 24, LabelColors.SOLID_LABEL_COLOR);
         evidenceTileHolder.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.BORDER_COLOR));
         
         UserInterfaceHelper.applyBoldLabel(statementLabel, "Statement", 24, LabelColors.SOLID_LABEL_COLOR);
         statementTileHolder.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, ThemeManager.BORDER_COLOR));
        
    }
    
    private void setComplaintCardInfromation(){
        
        ComplaintCard card = new ComplaintCard(FetchCardValuesDAO.getFilteredComplaintsById(complaintId));
        informationHolder.add(card);
    }
    
    private void loadSuspectList(){
        List<Suspect> suspectsList = FetchCardValuesDAO.getFilteredSuspectsById(complaintId);
        ScrollableCardPanel <Suspect> suspectPanel = new ScrollableCardPanel<>(suspectsList, SuspectCard :: new, "Suspect");

        viewSuspectCards.add(suspectPanel);
        viewSuspectCards.revalidate();
        viewSuspectCards.repaint();
    }
    
    private void loadEvidenceList(){
        List<Evidence> evidenceList = FetchCardValuesDAO.getFilteredEvidenceById(complaintId);
        ScrollableCardPanel <Evidence> evidencePanel = new ScrollableCardPanel<>(evidenceList, EvidenceCard :: new, "Evidence");

        viewEvidenceCards.add(evidencePanel);
        viewEvidenceCards.revalidate();
        viewEvidenceCards.repaint();
    }
    
    private void loadStatementList(){
        List<Statement> statementList = FetchCardValuesDAO.getFilteredStatementsById(complaintId);
        ScrollableCardPanel <Statement> statementPanel = new ScrollableCardPanel<>(statementList, StatementCard :: new, "Statement");

        viewStatementCards.add(statementPanel);
        viewStatementCards.revalidate();
        viewStatementCards.repaint();
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background = new javax.swing.JPanel();
        viewSuspectCardsHolder = new CustomBackground();
        suspectTileHolder = new javax.swing.JPanel();
        suspectLabel = new BoldLabel();
        viewSuspectCards = new javax.swing.JPanel();
        informationHolder = new CustomBackground();
        viewEvidenceCardsHolder = new CustomBackground();
        evidenceTileHolder = new javax.swing.JPanel();
        evidenceLabel = new BoldLabel();
        viewEvidenceCards = new javax.swing.JPanel();
        viewStatementCardsHolder = new CustomBackground();
        statementTileHolder = new javax.swing.JPanel();
        statementLabel = new BoldLabel();
        viewStatementCards = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        viewSuspectCardsHolder.setPreferredSize(new java.awt.Dimension(480, 559));

        suspectTileHolder.setOpaque(false);

        javax.swing.GroupLayout suspectTileHolderLayout = new javax.swing.GroupLayout(suspectTileHolder);
        suspectTileHolder.setLayout(suspectTileHolderLayout);
        suspectTileHolderLayout.setHorizontalGroup(
            suspectTileHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(suspectTileHolderLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(suspectLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        suspectTileHolderLayout.setVerticalGroup(
            suspectTileHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(suspectTileHolderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(suspectLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
                .addContainerGap())
        );

        viewSuspectCards.setMinimumSize(new java.awt.Dimension(470, 100));
        viewSuspectCards.setOpaque(false);
        viewSuspectCards.setPreferredSize(new java.awt.Dimension(480, 0));
        viewSuspectCards.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout viewSuspectCardsHolderLayout = new javax.swing.GroupLayout(viewSuspectCardsHolder);
        viewSuspectCardsHolder.setLayout(viewSuspectCardsHolderLayout);
        viewSuspectCardsHolderLayout.setHorizontalGroup(
            viewSuspectCardsHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(viewSuspectCardsHolderLayout.createSequentialGroup()
                .addComponent(viewSuspectCards, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(viewSuspectCardsHolderLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(suspectTileHolder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        viewSuspectCardsHolderLayout.setVerticalGroup(
            viewSuspectCardsHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(viewSuspectCardsHolderLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(suspectTileHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(viewSuspectCards, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        informationHolder.setPreferredSize(new java.awt.Dimension(795, 351));
        informationHolder.setLayout(new java.awt.BorderLayout());

        viewEvidenceCardsHolder.setPreferredSize(new java.awt.Dimension(530, 559));

        evidenceTileHolder.setOpaque(false);

        javax.swing.GroupLayout evidenceTileHolderLayout = new javax.swing.GroupLayout(evidenceTileHolder);
        evidenceTileHolder.setLayout(evidenceTileHolderLayout);
        evidenceTileHolderLayout.setHorizontalGroup(
            evidenceTileHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(evidenceTileHolderLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(evidenceLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        evidenceTileHolderLayout.setVerticalGroup(
            evidenceTileHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(evidenceTileHolderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(evidenceLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
                .addContainerGap())
        );

        viewEvidenceCards.setMinimumSize(new java.awt.Dimension(470, 100));
        viewEvidenceCards.setOpaque(false);
        viewEvidenceCards.setPreferredSize(new java.awt.Dimension(550, 0));
        viewEvidenceCards.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout viewEvidenceCardsHolderLayout = new javax.swing.GroupLayout(viewEvidenceCardsHolder);
        viewEvidenceCardsHolder.setLayout(viewEvidenceCardsHolderLayout);
        viewEvidenceCardsHolderLayout.setHorizontalGroup(
            viewEvidenceCardsHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(viewEvidenceCardsHolderLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(evidenceTileHolder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(viewEvidenceCardsHolderLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(viewEvidenceCards, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        viewEvidenceCardsHolderLayout.setVerticalGroup(
            viewEvidenceCardsHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(viewEvidenceCardsHolderLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(evidenceTileHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(viewEvidenceCards, javax.swing.GroupLayout.DEFAULT_SIZE, 495, Short.MAX_VALUE)
                .addContainerGap())
        );

        viewStatementCardsHolder.setOpaque(false);
        viewStatementCardsHolder.setPreferredSize(new java.awt.Dimension(525, 559));

        statementTileHolder.setOpaque(false);

        javax.swing.GroupLayout statementTileHolderLayout = new javax.swing.GroupLayout(statementTileHolder);
        statementTileHolder.setLayout(statementTileHolderLayout);
        statementTileHolderLayout.setHorizontalGroup(
            statementTileHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statementTileHolderLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(statementLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        statementTileHolderLayout.setVerticalGroup(
            statementTileHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(statementTileHolderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(statementLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 42, Short.MAX_VALUE)
                .addContainerGap())
        );

        viewStatementCards.setMinimumSize(new java.awt.Dimension(470, 100));
        viewStatementCards.setOpaque(false);
        viewStatementCards.setPreferredSize(new java.awt.Dimension(525, 0));
        viewStatementCards.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout viewStatementCardsHolderLayout = new javax.swing.GroupLayout(viewStatementCardsHolder);
        viewStatementCardsHolder.setLayout(viewStatementCardsHolderLayout);
        viewStatementCardsHolderLayout.setHorizontalGroup(
            viewStatementCardsHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(viewStatementCardsHolderLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(viewStatementCardsHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(viewStatementCards, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(statementTileHolder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        viewStatementCardsHolderLayout.setVerticalGroup(
            viewStatementCardsHolderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(viewStatementCardsHolderLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(statementTileHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(viewStatementCards, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );

        javax.swing.GroupLayout backgroundLayout = new javax.swing.GroupLayout(background);
        background.setLayout(backgroundLayout);
        backgroundLayout.setHorizontalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(informationHolder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(viewEvidenceCardsHolder, javax.swing.GroupLayout.DEFAULT_SIZE, 795, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(viewSuspectCardsHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(viewStatementCardsHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        backgroundLayout.setVerticalGroup(
            backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(backgroundLayout.createSequentialGroup()
                .addGroup(backgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addComponent(informationHolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(viewEvidenceCardsHolder, javax.swing.GroupLayout.PREFERRED_SIZE, 587, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(viewSuspectCardsHolder, javax.swing.GroupLayout.DEFAULT_SIZE, 944, Short.MAX_VALUE)
                    .addGroup(backgroundLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(viewStatementCardsHolder, javax.swing.GroupLayout.DEFAULT_SIZE, 938, Short.MAX_VALUE)))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(background, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel background;
    private javax.swing.JLabel evidenceLabel;
    private javax.swing.JPanel evidenceTileHolder;
    private javax.swing.JPanel informationHolder;
    private javax.swing.JLabel statementLabel;
    private javax.swing.JPanel statementTileHolder;
    private javax.swing.JLabel suspectLabel;
    private javax.swing.JPanel suspectTileHolder;
    private javax.swing.JPanel viewEvidenceCards;
    private javax.swing.JPanel viewEvidenceCardsHolder;
    private javax.swing.JPanel viewStatementCards;
    private javax.swing.JPanel viewStatementCardsHolder;
    private javax.swing.JPanel viewSuspectCards;
    private javax.swing.JPanel viewSuspectCardsHolder;
    // End of variables declaration//GEN-END:variables
}
