package utility.helper;

import java.awt.event.ActionListener;
import javax.swing.Timer;

public class DebounceHelper {

    private final Timer timer;

    // Constructor that sets up the debounce with a delay in milliseconds
    public DebounceHelper(int delay, ActionListener actionListener) {
        timer = new Timer(delay, actionListener);
        timer.setRepeats(false);
    }

    // Method to restart the timer on each keystroke (will reset the delay)
    public void reset() {
        timer.restart();
    }

}
