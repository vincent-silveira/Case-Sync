package ui.common.Information;

import utility.theme.colors.LabelColors;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import ui.views.card_components.CardBuilder;

public class ScrollableCardPanel<T> extends JPanel {

    private final List<T> dataList;
    private final CardBuilder<T> cardBuilder;
    private final String cardTypeName;

    private JPanel cardPanel;

    public ScrollableCardPanel(List<T> dataList, CardBuilder<T> cardBuilder, String cardTypeName) {
        this.dataList = dataList;
        this.cardBuilder = cardBuilder;
        this.cardTypeName = cardTypeName;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        setOpaque(false);

        // Create a scroll pane for vertical scrolling
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Smooth scrolling
        
        // Create a panel to hold cards in a vertical arrangement
        cardPanel = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Float opacity = (Float) getClientProperty("opacity");
                if (opacity != null) {
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacity));
                    super.paintComponent(g2d);
                    g2d.dispose();
                } else {
                    super.paintComponent(g);
                }
            }
        };
        cardPanel.setOpaque(false);
        scrollPane.setViewportView(cardPanel);

        add(scrollPane, BorderLayout.CENTER);

        // Add resize listener to update card layout if panel size changes
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                updateCards();
            }
        });

        updateCards();
    }

    protected void updateCards() {
        cardPanel.removeAll();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.insets = new Insets(15, 15, 15, 15); // Padding between cards
        gbc.fill = GridBagConstraints.HORIZONTAL; // Stretch cards horizontally
        if(cardTypeName.equalsIgnoreCase("Suspect")){
            gbc.weightx = 0;
        }else{
            gbc.weightx = 1.0; // Allow cards to take full width
        }
        

        if (dataList.isEmpty()) {
            gbc.gridy = 0;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.fill = GridBagConstraints.NONE;

            JLabel noDataLabel = new JLabel("No " + cardTypeName + "s found");
            noDataLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
            noDataLabel.setForeground(LabelColors.SOLID_LABEL_COLOR);

            cardPanel.add(noDataLabel, gbc);
        } else {
            // Add cards one below the other
            for (int i = 0; i < dataList.size(); i++) {
                gbc.gridy = i; // Each card on a new row
                JComponent card = cardBuilder.buildCard(dataList.get(i));
                card.setOpaque(false);
//                if(cardTypeName.equalsIgnoreCase("Suspect")){
//                    Dimension susCard = new Dimension(30, 30);
//                    card.setPreferredSize(susCard);
//                    card.setSize(susCard);
//                }
                System.out.println( cardTypeName+" "+card.getSize());
                cardPanel.add(card, gbc);
            }

            // Add vertical glue to push cards to the top
            gbc.gridy = dataList.size();
            gbc.weighty = 1.0; // Push remaining space to the bottom
            cardPanel.add(Box.createVerticalGlue(), gbc);
        }

        cardPanel.revalidate();
        cardPanel.repaint();
    }
}


//package ui.common.Information;
//
//import utility.theme.colors.LabelColors;
//import javax.swing.*;
//import java.awt.*;
//import java.util.List;
//import ui.views.card_components.CardBuilder;
//
//public class ScrollableCardPanel<T> extends JPanel {
//
//    private final List<T> dataList;
//    private final CardBuilder<T> cardBuilder;
//    private final String cardTypeName;
//
//    private JPanel cardPanel;
//
//    public ScrollableCardPanel(List<T> dataList, CardBuilder<T> cardBuilder, String cardTypeName) {
//        this.dataList = dataList;
//        this.cardBuilder = cardBuilder;
//        this.cardTypeName = cardTypeName;
//        initComponents();
//    }
//
//    private void initComponents() {
//        setLayout(new BorderLayout());
//        setOpaque(false);
//
//        // Create a scroll pane for vertical scrolling
//        JScrollPane scrollPane = new JScrollPane();
//        scrollPane.setOpaque(false);
//        scrollPane.getViewport().setOpaque(false);
//        scrollPane.setBorder(null);
//        scrollPane.getVerticalScrollBar().setUnitIncrement(16); // Smooth scrolling
//        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER); // Hide vertical scrollbar
//
//        // Create a panel to hold cards in a vertical arrangement
//        cardPanel = new JPanel(new GridBagLayout()) {
//            @Override
//            protected void paintComponent(Graphics g) {
//                Float opacity = (Float) getClientProperty("opacity");
//                if (opacity != null) {
//                    Graphics2D g2d = (Graphics2D) g.create();
//                    g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacity));
//                    super.paintComponent(g2d);
//                    g2d.dispose();
//                } else {
//                    super.paintComponent(g);
//                }
//            }
//        };
//        cardPanel.setOpaque(false);
//        scrollPane.setViewportView(cardPanel);
//
//        add(scrollPane, BorderLayout.CENTER);
//
//        // Add resize listener to update card layout if panel size changes
//        addComponentListener(new java.awt.event.ComponentAdapter() {
//            @Override
//            public void componentResized(java.awt.event.ComponentEvent e) {
//                updateCards();
//            }
//        });
//
//        updateCards();
//    }
//
//    protected void updateCards() {
//        cardPanel.removeAll();
//
//        GridBagConstraints gbc = new GridBagConstraints();
//        gbc.gridx = 0;
//        gbc.anchor = GridBagConstraints.NORTHWEST;
//        gbc.insets = new Insets(15, 15, 15, 15); // Padding between cards
//        gbc.fill = GridBagConstraints.HORIZONTAL; // Stretch cards horizontally
//        if(cardTypeName.equalsIgnoreCase("Suspect")){
//            gbc.weightx = 0;
//        }else{
//            gbc.weightx = 1.0; // Allow cards to take full width
//        }
//        
//
//        if (dataList.isEmpty()) {
//            gbc.gridy = 0;
//            gbc.anchor = GridBagConstraints.CENTER;
//            gbc.fill = GridBagConstraints.NONE;
//
//            JLabel noDataLabel = new JLabel("No " + cardTypeName + "s found");
//            noDataLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
//            noDataLabel.setForeground(LabelColors.SOLID_LABEL_COLOR);
//
//            cardPanel.add(noDataLabel, gbc);
//        } else {
//            // Calculate available width for cards (panel width minus insets)
//            int panelWidth = cardPanel.getWidth();
//            if (panelWidth == 0) {
//                // If panel width isn’t available yet, use the scroll pane’s viewport width
//                panelWidth = getWidth();
//            }
//            int cardWidth = panelWidth - (gbc.insets.left + gbc.insets.right); // Subtract padding
//
//            // Add cards one below the other
//            for (int i = 0; i < dataList.size(); i++) {
//                gbc.gridy = i; // Each card on a new row
//                JComponent card = cardBuilder.buildCard(dataList.get(i));
//                card.setOpaque(false);
//
//                // Force the card to stretch to the available width
//                Dimension cardSize = card.getPreferredSize();
//                card.setPreferredSize(new Dimension(cardWidth, cardSize.height));
//                card.setMaximumSize(new Dimension(Integer.MAX_VALUE, cardSize.height)); // Allow horizontal growth
//
//                cardPanel.add(card, gbc);
//            }
//
//            // Add vertical glue to push cards to the top
//            gbc.gridy = dataList.size();
//            gbc.weighty = 1.0; // Push remaining space to the bottom
//            cardPanel.add(Box.createVerticalGlue(), gbc);
//        }
//
//        cardPanel.revalidate();
//        cardPanel.repaint();
//    }
//}