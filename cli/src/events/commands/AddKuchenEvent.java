
package events.commands;

import events.CLIEvent;
import kuchen.Allergen;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collection;

public class AddKuchenEvent implements CLIEvent {

    private final Hersteller hersteller;
    private final Collection<Allergen> allergene;
    private final int naehrwert;
    private final Duration haltbarkeit;
    private final BigDecimal preis;
    private final String obstsorte;

    public AddKuchenEvent(Hersteller hersteller, Collection<Allergen> allergene,
                          int naehrwert, Duration haltbarkeit, BigDecimal preis, String obstsorte) {

        this.hersteller = hersteller;
        this.allergene = allergene;
        this.naehrwert = naehrwert;
        this.haltbarkeit = haltbarkeit;
        this.preis = preis;
        this.obstsorte = obstsorte;
    }

    public Hersteller getHersteller() {
        return hersteller;
    }

    public Collection<Allergen> getAllergene() {
        return allergene;
    }

    public int getNaehrwert() {
        return naehrwert;
    }

    public Duration getHaltbarkeit() {
        return haltbarkeit;
    }

    public BigDecimal getPreis() {
        return preis;
    }

    public String getObstsorte() {
        return obstsorte;
    }
}
