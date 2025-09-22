package ui.views.card_components;

import javax.swing.JComponent;

@FunctionalInterface
public interface CardBuilder<T> {

    JComponent buildCard(T data);
}
