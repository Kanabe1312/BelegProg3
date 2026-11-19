
package events.commands;

import events.CLIEvent;

import java.util.Date;

public class UpdateInspektionsdatumEvent implements CLIEvent {

    private final int fachnummer;
    private final Date datum;

    public UpdateInspektionsdatumEvent(int fachnummer, Date datum) {
        this.fachnummer = fachnummer;
        this.datum = datum;
    }

    public int getFachnummer() {
        return fachnummer;
    }

    public Date getDatum() {
        return datum;
    }
}
