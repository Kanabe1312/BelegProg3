
package events.commands;

import events.CLIEvent;

public class DeleteKuchenEvent implements CLIEvent {

    private final int fachnummer;

    public DeleteKuchenEvent(int fachnummer) {
        this.fachnummer = fachnummer;
    }

    public int getFachnummer() {
        return fachnummer;
    }
}
