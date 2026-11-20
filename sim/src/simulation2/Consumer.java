
package simulation2;

import domainLogic.KuchenOperation;
import domainLogic.VerwaltbarerKuchen;

import java.util.Random;

public class Consumer extends Thread {

    private final KuchenOperation kuchenOperation;
    private final Random random = new Random();
    private final int consumerId;

    public Consumer(KuchenOperation kuchenOperation, int consumerId) {
        this.kuchenOperation = kuchenOperation;
        this.consumerId = consumerId;
    }

    @Override
    public void run() {

        while (true) {

            System.out.println("[Consumer " + consumerId + "] Rufe Kuchenliste ab...");

            VerwaltbarerKuchen[] kuchenListe = kuchenOperation.auflisten();

            if (kuchenListe.length == 0) {
                System.out.println("[Consumer " + consumerId + "] Keine Kuchen vorhanden.");
                continue;
            }

            System.out.println("[Consumer " + consumerId + "] " + kuchenListe.length + " Kuchen gefunden.");

            int zufallsIndex = random.nextInt(kuchenListe.length);

            VerwaltbarerKuchen ausgewaehlterKuchen = kuchenListe[zufallsIndex];

            System.out.println("[Consumer " + consumerId + "] Waehle Kuchen mit Fachnummer " + ausgewaehlterKuchen.getFachnummer());

            boolean erfolgreich = kuchenOperation.loeschen(ausgewaehlterKuchen);

            if (!erfolgreich) {
                System.out.println("[Consumer " + consumerId + "] Loeschen nicht moeglich.");
            }
        }
    }
}
