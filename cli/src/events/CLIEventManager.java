
package events;

import java.util.ArrayList;
import java.util.List;

public class CLIEventManager {

    private final List<CLIEventListener> listeners = new ArrayList<>();

    public void addListener(CLIEventListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(CLIEventListener listener) {
        listeners.remove(listener);
    }

    public void notifyListeners(CLIEvent event) {
        if (event == null) {
            return;
        }

        for (CLIEventListener listener : listeners) {
            listener.onEvent(event);
        }
    }
}
