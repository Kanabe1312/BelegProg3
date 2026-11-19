
package services;

import domainLogic.KuchenOperation;
import domainLogic.ObstkuchenImpl;
import domainLogic.VerwaltbarerKuchen;
import kuchen.Allergen;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collection;
import java.util.Date;

public class CLICommandServiceImpl implements CLICommandService {

    private final KuchenOperation kuchenOperation;

    public CLICommandServiceImpl(KuchenOperation kuchenOperation) {
        this.kuchenOperation = kuchenOperation;
    }

    @Override
    public boolean addKuchen(Hersteller hersteller,
                             Collection<Allergen> allergene, int naehrwert,
                             Duration haltbarkeit, BigDecimal preis, String obstsorte) {

        VerwaltbarerKuchen kuchen = new ObstkuchenImpl(hersteller, allergene, naehrwert,
                haltbarkeit, preis, obstsorte, null
        );

        return kuchenOperation.einfugen(kuchen);
    }

    @Override
    public boolean updateInspektionsdatum(int fachnummer, Date datum) {
        for (VerwaltbarerKuchen kuchen : kuchenOperation.auflisten()) {
            if (kuchen.getFachnummer() == fachnummer) {
                return kuchenOperation.aendern(kuchen, datum);
            }
        }

        return false;
    }

    @Override
    public boolean deleteKuchen(int fachnummer) {
        for (VerwaltbarerKuchen kuchen : kuchenOperation.auflisten()) {
            if (kuchen.getFachnummer() == fachnummer) {
                return kuchenOperation.loeschen(kuchen);
            }
        }

        return false;
    }
}
