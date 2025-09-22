package utility.custom_ui_components.fields;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;
import java.awt.*;
import java.awt.event.*;

import utility.theme.colors.FieldColors;

public class CustomComboBox<E> extends JComboBox<E> {

    private final int curveRadius = 20;
    private final int borderThickness = 1;
    private final int focusedBorderThickness = 2;
    private boolean isFocused = false;
    private boolean isHovered = false;

    private Color currentBgColor;

    public CustomComboBox() {
        setEditable(true);
        initUI();
    }

    public CustomComboBox(E[] items) {
        super(items);
        setEditable(true);
        initUI();
    }

    private void initUI() {
        setOpaque(false);
        setFont(new Font("SansSerif", Font.PLAIN, 16));
        setForeground(FieldColors.DEFAULT_FG_COLOR);
        setBackground(FieldColors.INPUT_BG_COLOR);
        setMaximumRowCount(4);
        setBorder(new EmptyBorder(5, 10, 5, 10));
        setRenderer(new RoundedCellRenderer());
        setUI(new RoundedComboBoxUI());

        currentBgColor = FieldColors.INPUT_BG_COLOR;

        Component editor = getEditor().getEditorComponent();
        if (editor instanceof JTextField field) {
            field.setOpaque(false);
            field.setBorder(new EmptyBorder(5, 10, 5, 10));
            field.setFont(getFont());
            field.setForeground(FieldColors.DEFAULT_FG_COLOR);
            field.setCaretColor(FieldColors.CARET_COLOR);
            field.setDisabledTextColor(FieldColors.LIGHT_FG_COLOR);
            field.setBackground(currentBgColor);
            field.setSelectionColor(FieldColors.SELECTION_COLOR);
            field.setSelectedTextColor(FieldColors.SELECTED_TEXT_COLOR);

            field.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    isHovered = true;
                    updateBg();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false;
                    updateBg();
                }
            });

            field.addMouseMotionListener(new MouseMotionAdapter() {
                @Override
                public void mouseMoved(MouseEvent e) {
                    if (!isHovered) {
                        isHovered = true;
                        updateBg();
                    }
                }
            });
        }

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                isHovered = true;
                updateBg();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                updateBg();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (!isHovered) {
                    isHovered = true;
                    updateBg();
                }
            }
        });

        getEditor().getEditorComponent().addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                isFocused = true;
                updateBg();
            }

            @Override
            public void focusLost(FocusEvent e) {
                isFocused = false;
                updateBg();
            }
        });
    }

    private void updateEditorBg() {
        Component editor = getEditor().getEditorComponent();
        if (editor instanceof JTextField field) {
            field.setBackground(currentBgColor);
        }
    }

    private void updateBg() {
        currentBgColor = isHovered ? FieldColors.INPUT_BG_HOVER_COLOR : FieldColors.INPUT_BG_COLOR;
        updateEditorBg();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        int width = getWidth();
        int height = getHeight();
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(currentBgColor);
        g2.fillRoundRect(0, 0, width, height, curveRadius, curveRadius);
        g2.dispose();

        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        int width = getWidth();
        int height = getHeight();

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Color border = isFocused ? FieldColors.EFFECT_BLUE : FieldColors.BORDER_COLOR;
        int thickness = isFocused ? focusedBorderThickness : borderThickness;

        g2.setColor(border);
        g2.setStroke(new BasicStroke(thickness));
        g2.drawRoundRect(thickness / 2, thickness / 2,
            width - thickness, height - thickness,
            curveRadius, curveRadius);
        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        Component editor = getEditor().getEditorComponent();
        if (editor instanceof JTextField field) {
            field.setForeground(FieldColors.DEFAULT_FG_COLOR);
            field.setBackground(currentBgColor);
            field.setCaretColor(FieldColors.CARET_COLOR);
            field.setSelectionColor(FieldColors.SELECTION_COLOR);
            field.setSelectedTextColor(FieldColors.SELECTED_TEXT_COLOR);
        }
    }

    public void applyTheme() {
        updateBg();
        setForeground(FieldColors.DEFAULT_FG_COLOR);
        Component editor = getEditor().getEditorComponent();
        if (editor instanceof JTextField field) {
            field.setFont(new Font("SansSerif", Font.PLAIN, 16));
            field.setForeground(FieldColors.DEFAULT_FG_COLOR);
            field.setCaretColor(FieldColors.CARET_COLOR);
            field.setBackground(currentBgColor);
            field.setSelectionColor(FieldColors.SELECTION_COLOR);
            field.setSelectedTextColor(FieldColors.SELECTED_TEXT_COLOR);
        }
        repaint();
    }

    private class RoundedCellRenderer extends DefaultListCellRenderer {

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
            boolean isSelected, boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            label.setOpaque(true);
            label.setBorder(new EmptyBorder(5, 10, 5, 10));
            label.setBackground(isSelected ? FieldColors.SELECTION_COLOR : FieldColors.INPUT_BG_COLOR);
            label.setForeground(isSelected ? FieldColors.SELECTED_TEXT_COLOR : FieldColors.DEFAULT_FG_COLOR);
            return label;
        }
    }

    private class RoundedComboBoxUI extends BasicComboBoxUI {

        private JButton arrowButton;

        @Override
        protected JButton createArrowButton() {
            arrowButton = new JButton("\u25BC");
            arrowButton.setBorder(null);
            arrowButton.setContentAreaFilled(false);
            arrowButton.setFocusPainted(false);
            arrowButton.setOpaque(false);
            arrowButton.setForeground(FieldColors.DEFAULT_FG_COLOR);
            arrowButton.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            return arrowButton;
        }

        @Override
        protected ComboPopup createPopup() {
            BasicComboPopup popup = new BasicComboPopup(comboBox) {
                @Override
                public void show() {
                    list.setBackground(FieldColors.INPUT_BG_COLOR);
                    list.setForeground(FieldColors.DEFAULT_FG_COLOR);
                    list.setSelectionBackground(FieldColors.SELECTION_COLOR);
                    list.setSelectionForeground(FieldColors.SELECTED_TEXT_COLOR);
                    super.show();
                }
            };
            popup.setBorder(BorderFactory.createLineBorder(FieldColors.BORDER_COLOR));
            return popup;
        }
    }
}
