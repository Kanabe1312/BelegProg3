package domainLogic;

import kuchen.Allergen;
import streams.SerializableItem;
import verwaltung.Hersteller;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class KuchenOperation extends SerializableItem implements java.io.Serializable {

    private static  final long serialVersionUID=1L;

    private final List<VerwaltbarerKuchen> kuchenListe = new ArrayList<>();
    private final int kapazitaet;
    private final List<Hersteller> herstellerList = new ArrayList<>();

    //SIMULATION2
    private final List<GLObserver> observers = new CopyOnWriteArrayList<>();



    public void addObserver(GLObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    public void removeObserver(GLObserver observer) {
        observers.remove(observer);
    }

    private void notifyKuchenEingefuegt(VerwaltbarerKuchen kuchen) {
        for (GLObserver observer : observers) {
            observer.onKuchenEingefuegt(kuchen);
        }
    }

    private void notifyKuchenGeloescht(VerwaltbarerKuchen kuchen) {
        for (GLObserver observer : observers) {
            observer.onKuchenGeloescht(kuchen);
        }
    }
    //SIMULATION2 ENDE



    public boolean einfugen(VerwaltbarerKuchen kuchen) {

        synchronized (this) {
            if (kuchen == null) {
                return false;
            }

            if (kuchenListe.contains(kuchen)) {
                return false;
            }

            if (kuchenListe.size() >= kapazitaet) {
                return false;
            }

            if (kuchen.getHersteller() == null ||
                    kuchen.getHersteller().getName() == null) {
                return false;
            }

            boolean herstellerVorhanden = false;

            for (Hersteller hersteller : herstellerList) {
                if (hersteller.getName() != null &&
                        hersteller.getName().equals(kuchen.getHersteller().getName())) {
                    herstellerVorhanden = true;
                    break;
                }
            }

            if (!herstellerVorhanden) {
                return false;
            }

            int fachnummer = 1;

            while (fachnummer <= kapazitaet) {
                boolean belegt = false;

                for (VerwaltbarerKuchen vorhandenerKuchen : kuchenListe) {
                    if (vorhandenerKuchen.getFachnummer() == fachnummer) {
                        belegt = true;
                        break;
                    }
                }

                if (!belegt) {
                    break;
                }

                fachnummer++;
            }

            if (fachnummer > kapazitaet) {
                return false;
            }

            ((VerwaltbarerKuchenBasis) kuchen).setFachnummer(fachnummer);
            kuchen.setEinfuegedatum(new Date());
            kuchenListe.add(kuchen);
        }

        notifyKuchenEingefuegt(kuchen);
        return true;
    }

    public synchronized boolean aendern(VerwaltbarerKuchen kuchen, Date inspektionsDatum) {
        if (kuchen == null || inspektionsDatum == null) {
            return false;
        }
        if (!kuchenListe.contains(kuchen)) {
            return false;
        }
        kuchen.setInspektionsdatum(inspektionsDatum);

        notifyAll();

        return true;
    }

    public boolean loeschen(VerwaltbarerKuchen kuchen) {

        if (kuchen == null) {
            return false;
        }
        synchronized (this) {
            if (!kuchenListe.remove(kuchen)) {
                return false;
            }
        }

        notifyKuchenGeloescht(kuchen);
        return true;
    }

    //SIMULATION3
    public boolean einfuegenWartend(VerwaltbarerKuchen kuchen) throws InterruptedException {

        synchronized (this) {
            while (kuchenListe.size() >= kapazitaet) {
                wait();
            }

            if (kuchen == null || kuchenListe.contains(kuchen)) {
                return false;
            }

            if (kuchen.getHersteller() == null || kuchen.getHersteller().getName() == null) {
                return false;
            }
            boolean herstellerVorhanden = false;

            for (Hersteller hersteller : herstellerList) {
                if (hersteller.getName() != null && hersteller.getName().equals(kuchen.getHersteller().getName())) {
                    herstellerVorhanden = true;
                    break;
                }
            }
            if (!herstellerVorhanden) {
                return false;
            }

            int fachnummer = 1;

            while (fachnummer <= kapazitaet) {
                boolean belegt = false;

                for (VerwaltbarerKuchen vorhandenerKuchen : kuchenListe) {
                    if (vorhandenerKuchen.getFachnummer() == fachnummer) {
                        belegt = true;
                        break;
                    }
                }

                if (!belegt) {
                    break;
                }
                fachnummer++;
            }

            if (fachnummer > kapazitaet) {
                return false;
            }

            ((VerwaltbarerKuchenBasis) kuchen).setFachnummer(fachnummer);
            kuchen.setEinfuegedatum(new Date());
            kuchenListe.add(kuchen);
            notifyAll();
        }

        notifyKuchenEingefuegt(kuchen);
        return true;
    }

    //QUELLE : OpenAI Gpt-6,20.11.2026
    public VerwaltbarerKuchen loeschenAeltestenWartend() throws InterruptedException {

        VerwaltbarerKuchen geloeschterKuchen;

        synchronized (this) {


            while (kuchenListe.stream()
                    .noneMatch(k -> k.getInspektionsdatum() != null)) {
                wait();
            }

            geloeschterKuchen = null;

            for (VerwaltbarerKuchen kuchen : kuchenListe) {

                Date aktuellesDatum = kuchen.getInspektionsdatum();

                if (aktuellesDatum != null &&
                        (geloeschterKuchen == null ||
                                aktuellesDatum.before(geloeschterKuchen.getInspektionsdatum()))) {

                    geloeschterKuchen = kuchen;
                }
            }

            kuchenListe.remove(geloeschterKuchen);

            notifyAll();
        }

        notifyKuchenGeloescht(geloeschterKuchen);

        return geloeschterKuchen;
    }
    //QUELLE ENDE





    public synchronized VerwaltbarerKuchen[] auflisten() {
        return kuchenListe.toArray(new VerwaltbarerKuchen[0]);
    }

    public int getKapazitaet(){
        return kapazitaet;
    }

    public KuchenOperation(int kapazitaet) {
        if (kapazitaet < 0) {
            throw new IllegalArgumentException("Kapazitaet darf nicht negativ sein.");
        }
        this.kapazitaet = kapazitaet;
    }

    public synchronized boolean herstellerEinfuegen(Hersteller hersteller) {
        if (hersteller == null || hersteller.getName() == null) {
            return false;
        }

        for (Hersteller vorhandenerHersteller : herstellerList) {
            if (vorhandenerHersteller.getName().equals(hersteller.getName())) {
                return false;
            }
        }
        herstellerList.add(hersteller);
        return true;
    }


    //QUELLE : OpenAI Gpt-6,26.10.2026

    public synchronized Map<Hersteller, Integer> herstellerAuflisten() {
        Map<Hersteller, Integer> ergebnis = new LinkedHashMap<>();

        for (Hersteller hersteller : herstellerList) {
            ergebnis.put(hersteller, 0);
        }

        for (VerwaltbarerKuchen kuchen : kuchenListe) {
            Hersteller hersteller = kuchen.getHersteller();

            for (Hersteller registriert : herstellerList) {
                if (registriert.getName().equals(hersteller.getName())) {
                    ergebnis.put(registriert, ergebnis.get(registriert) + 1);
                    break;
                }
            }
        }

        return ergebnis;
    }
    // QUELLE ENDE

    public synchronized Set<Allergen> allergeneVorhanden() {
        Set<Allergen> vorhanden = new HashSet<>();

        for (VerwaltbarerKuchen kuchen : kuchenListe) {
            Collection<Allergen> allergene = kuchen.getAllergene();

            if (allergene != null) {
                vorhanden.addAll(allergene);
            }
        }

        return vorhanden;
    }

    public synchronized Set<Allergen> allergeneAbwesend() {
        Set<Allergen> abwesend = new HashSet<>();

        for (Allergen allergen : Allergen.values()) {
            abwesend.add(allergen);
        }

        abwesend.removeAll(allergeneVorhanden());

        return abwesend;
    }

    //QUELLE : OpenAI Gpt-6,26.10.2026
    public synchronized boolean herstellerLoeschen(Hersteller hersteller) {
        if (hersteller == null || hersteller.getName() == null) {
            return false;
        }
        Hersteller registrierterHersteller = null;

        for (Hersteller vorhandenerHersteller : herstellerList) {
            if (vorhandenerHersteller.getName().equals(hersteller.getName())) {
                registrierterHersteller = vorhandenerHersteller;
                break;
            }
        }

        if (registrierterHersteller == null) {
            return false;
        }

        String herstellerName = registrierterHersteller.getName();

        kuchenListe.removeIf(kuchen -> kuchen.getHersteller() != null && kuchen.getHersteller().getName() != null
                && kuchen.getHersteller().getName().equals(herstellerName)
        );

        herstellerList.remove(registrierterHersteller);
        return true;
    }
    // QUELLE ENDE


    public synchronized boolean tauscheFachnummer(
            VerwaltbarerKuchen erster,
            VerwaltbarerKuchen zweiter) {

        if (erster == null || zweiter == null) {
            return false;
        }

        if (erster.equals(zweiter)) {
            return false;
        }

        if (!kuchenListe.contains(erster)
                || !kuchenListe.contains(zweiter)) {
            return false;
        }

        int ersteFachnummer = erster.getFachnummer();
        int zweiteFachnummer = zweiter.getFachnummer();

        ((VerwaltbarerKuchenBasis) erster)
                .setFachnummer(zweiteFachnummer);

        ((VerwaltbarerKuchenBasis) zweiter)
                .setFachnummer(ersteFachnummer);

        return true;
    }




}
