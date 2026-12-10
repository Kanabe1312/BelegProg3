
package gui.service;

import domainLogic.HerstellerImpl;
import domainLogic.KuchenOperation;
import domainLogic.ObstkuchenImpl;
import domainLogic.VerwaltbarerKuchen;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class KuchenGuiService {

    private final KuchenOperation kuchenOperation;

    public KuchenGuiService() {
        this.kuchenOperation = new KuchenOperation(100);
    }

    public List<Hersteller> getHersteller() {
        return new ArrayList<>(
                kuchenOperation.herstellerAuflisten().keySet()
        );
    }

    public void addHersteller(String name) {
        if (name == null || name.isBlank()) {
            return;
        }

        kuchenOperation.herstellerEinfuegen(
                new HerstellerImpl(name.trim())
        );
    }

    public void removeHersteller(Hersteller hersteller) {
        if (hersteller != null) {
            kuchenOperation.herstellerLoeschen(hersteller);
        }
    }

    public List<VerwaltbarerKuchen> getKuchen() {
        return new ArrayList<>(
                List.of(kuchenOperation.auflisten())
        );
    }

    public boolean addObstkuchen(
            Hersteller hersteller,
            String obstsorte,
            BigDecimal preis,
            int naehrwert,
            int haltbarkeitTage
    ) {
        if (hersteller == null || obstsorte == null
                || obstsorte.isBlank() || preis == null
                || naehrwert < 0 || haltbarkeitTage <= 0) {
            return false;
        }

        ObstkuchenImpl kuchen = new ObstkuchenImpl(
                hersteller,
                List.of(),
                naehrwert,
                Duration.ofDays(haltbarkeitTage),
                preis,
                obstsorte.trim(),
                null
        );

        return kuchenOperation.einfugen(kuchen);
    }

    public boolean updateInspektionsdatum(VerwaltbarerKuchen kuchen) {
        return kuchenOperation.aendern(kuchen, new Date());
    }

    public boolean removeObstkuchen(VerwaltbarerKuchen kuchen) {
        return kuchenOperation.loeschen(kuchen);
    }


    public boolean tauscheFachnummer(
            VerwaltbarerKuchen erster,
            VerwaltbarerKuchen zweiter) {

        return kuchenOperation.tauscheFachnummer(erster, zweiter);
    }



}
