
package simulation3;

import domainLogic.KuchenOperation;
import domainLogic.VerwaltbarerKuchen;

public class StateObserver extends Thread {

    private final KuchenOperation kuchenOperation;
    private final long intervall;

    public StateObserver(KuchenOperation kuchenOperation, long intervall) {
        this.kuchenOperation = kuchenOperation;
        this.intervall = intervall;
    }



    @Override
    public void run() {

        while (!isInterrupted()) {

            System.out.println("\n========== GESCHÄFTSLOGIK STATUS ==========");
            VerwaltbarerKuchen[] kuchenListe = kuchenOperation.auflisten();
            System.out.println("Anzahl Kuchen: " + kuchenListe.length);

            if (kuchenListe.length == 0) {
                System.out.println("Keine Kuchen vorhanden.");
            } else {
                for (VerwaltbarerKuchen kuchen : kuchenListe) {
                    System.out.println("Fachnummer: " + kuchen.getFachnummer() + " | Inspektionsdatum: " + kuchen.getInspektionsdatum());
                }
            }
            System.out.println("===========================================\n");

            try {
                Thread.sleep(intervall);
            } catch (InterruptedException e) {
                interrupt();
            }
        }
    }
}
