package utility.others;

import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

public class MouseUtil {

    public static void addMouseActionToAll(Consumer<MouseEvent> action, Component... components) {
        MouseAdapter listener = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                action.accept(e);
            }
        };

        for (Component comp : components) {
            comp.addMouseListener(listener);
        }
    }

}
