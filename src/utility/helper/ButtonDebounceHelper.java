package utility.helper;

import javax.swing.JButton;
import javax.swing.Timer;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonDebounceHelper {

    private static Timer debounceTimer = null;

    public static void debounce(JButton button, int delayMillis) {
        // Cancel any existing timer (this will cancel the previous action if a new click occurs)
        if (debounceTimer != null && debounceTimer.isRunning()) {
            debounceTimer.stop();
        }

        // Disable the button to prevent further clicks during debounce
        button.setEnabled(false);

        // Start a new timer to re-enable the button after the delay
        debounceTimer = new Timer(delayMillis, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                button.setEnabled(true);
            }
        });

        debounceTimer.setRepeats(false);
        debounceTimer.start();
    }
}
