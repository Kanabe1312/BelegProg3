
package simulation3;

import domainLogic.KuchenOperation;
import domainLogic.VerwaltbarerKuchen;

import java.util.Date;
import java.util.Random;

public class Inspector extends Thread {

    private final KuchenOperation kuchenOperation;
    private final Random random = new Random();
    private final int id;

    public Inspector(int id, KuchenOperation kuchenOperation) {
        this.id = id;
        this.kuchenOperation = kuchenOperation;
    }

    @Override
    public void run() {
        while (!isInterrupted()) {

            VerwaltbarerKuchen[] kuchenListe = kuchenOperation.auflisten();

            if (kuchenListe.length > 0) {

                int index = random.nextInt(kuchenListe.length);
                VerwaltbarerKuchen kuchen = kuchenListe[index];

                boolean erfolgreich = kuchenOperation.aendern(kuchen, new Date());

                if (erfolgreich) {
                    System.out.println("[Inspector " + id + "] Kuchen in Fach " + kuchen.getFachnummer() + " inspiziert.");
                }

            } else {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    interrupt();
                }
            }
        }
    }
}
