
package simulation3;

import domainLogic.KuchenOperation;
import domainLogic.VerwaltbarerKuchen;

import java.util.Date;

public class Consumer extends Thread {

    private final KuchenOperation kuchenOperation;
    private final int id;

    public Consumer(int id, KuchenOperation kuchenOperation) {
        this.id = id;
        this.kuchenOperation = kuchenOperation;
    }

    @Override
    public void run() {

        while (!isInterrupted()) {

            try {
                VerwaltbarerKuchen kuchen = kuchenOperation.loeschenAeltestenWartend();

                Date inspektionsdatum = kuchen.getInspektionsdatum();
                System.out.println("[Consumer " + id + "] Kuchen geloescht: Fachnummer " + kuchen.getFachnummer() + " | Inspektionsdatum: " + inspektionsdatum);

            } catch (InterruptedException e) {
                interrupt();
            }
        }
    }
}
