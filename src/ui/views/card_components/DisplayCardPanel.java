package ui.views.card_components;

import utility.theme.colors.LabelColors;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;

public class DisplayCardPanel<T> extends JPanel {

    private static int currentPage = 1;
    private int pageSize = 10;

    private final List<T> dataList;
    private final CardBuilder<T> cardBuilder;
    private final String cardTypeName;

    private JPanel cardPanel;
    private JLabel pageNumberLabel;
    private JButton prevBtn, nextBtn;

    public DisplayCardPanel(List<T> dataList, CardBuilder<T> cardBuilder, String cardTypeName) {
        this.dataList = dataList;
        this.cardBuilder = cardBuilder;
        this.cardTypeName = cardTypeName;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        setOpaque(false);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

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

        JPanel paginationPanel = new JPanel();
        paginationPanel.setLayout(new BoxLayout(paginationPanel, BoxLayout.X_AXIS));
        paginationPanel.setOpaque(false);
        paginationPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));

        prevBtn = new JButton("<");
        nextBtn = new JButton(">");

        styleButton(prevBtn);
        styleButton(nextBtn);

        prevBtn.addActionListener(this::goToPreviousPage);
        nextBtn.addActionListener(this::goToNextPage);

        pageNumberLabel = new JLabel("Page 1");
        pageNumberLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        pageNumberLabel.setForeground(LabelColors.SOLID_LABEL_COLOR);

        paginationPanel.add(Box.createHorizontalGlue());
        paginationPanel.add(prevBtn);
        paginationPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        paginationPanel.add(pageNumberLabel);
        paginationPanel.add(Box.createRigidArea(new Dimension(10, 0)));
        paginationPanel.add(nextBtn);
        paginationPanel.add(Box.createHorizontalGlue());

        add(scrollPane, BorderLayout.CENTER);
        add(paginationPanel, BorderLayout.SOUTH);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updateCards();
            }
        });

        updateCards();
    }

    private void styleButton(JButton button) {
        button.setPreferredSize(new Dimension(40, 40));
        button.setFont(new Font("SansSerif", Font.BOLD, 18));
    }

    protected void updateCards() {
        cardPanel.removeAll();

        if (dataList.isEmpty()) {
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.fill = GridBagConstraints.NONE;

            JLabel noDataLabel = new JLabel("No " + cardTypeName + "s found");
            noDataLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
            noDataLabel.setForeground(LabelColors.SOLID_LABEL_COLOR);

            cardPanel.add(noDataLabel, gbc);

            cardPanel.revalidate();
            cardPanel.repaint();
        } else {
            int panelWidth = getWidth();
            int panelHeight = getHeight() - 80;

            JComponent sampleCard = cardBuilder.buildCard(dataList.get(0));
            Dimension cardSize = sampleCard.getPreferredSize();

            int cardW = cardSize.width;
            int cardH = cardSize.height;

            int cols = Math.max(panelWidth / (cardW + 30), 1);
            int rows = Math.max(panelHeight / (cardH + 30), 1);
            pageSize = cols * rows;

            GridBagConstraints baseGbc = new GridBagConstraints();
            baseGbc.insets = new Insets(15, 15, 15, 15);
            baseGbc.anchor = GridBagConstraints.NORTHWEST;

            int start = (currentPage - 1) * pageSize;
            int end = Math.min(start + pageSize, dataList.size());

            int totalCards = end - start;
            int[] cardIndex = {0}; // index holder for timer

            Timer timer = new Timer(50, null); // 50ms delay between each card
            timer.addActionListener(e -> {
                if (cardIndex[0] < totalCards) {
                    int i = start + cardIndex[0];
                    int row = (cardIndex[0] / cols);
                    int col = (cardIndex[0] % cols);

                    GridBagConstraints gbc = (GridBagConstraints) baseGbc.clone();
                    gbc.gridx = col;
                    gbc.gridy = row;

                    JComponent card = cardBuilder.buildCard(dataList.get(i));
                    card.setOpaque(false);

                    cardPanel.add(card, gbc);
                    cardPanel.revalidate();
                    cardPanel.repaint();

                    cardIndex[0]++;
                } else {
                    timer.stop();
                }
            });

            timer.start();
        }

        updatePaginationButtons();
    }

    private void updatePaginationButtons() {
        prevBtn.setEnabled(currentPage > 1);
        nextBtn.setEnabled(currentPage * pageSize < dataList.size());
        pageNumberLabel.setText("Page " + currentPage);
    }

    private void goToNextPage(ActionEvent e) {
        if (currentPage * pageSize < dataList.size()) {
            currentPage++;
            updateCards();
        }
    }

    private void goToPreviousPage(ActionEvent e) {
        if (currentPage > 1) {
            currentPage--;
            updateCards();
        }
    }

    // page value holder
    public static int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int page) {
        this.currentPage = page;
    }
}
