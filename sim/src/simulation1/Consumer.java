package simulation1;

import domainLogic.KuchenOperation;
import domainLogic.VerwaltbarerKuchen;
import kuchen.Kuchen;

import java.util.Random;

public class Consumer extends Thread{

    private final KuchenOperation kuchenOperation;
    private final Random random = new Random();

    public Consumer(KuchenOperation kuchenOperation){
        this.kuchenOperation= kuchenOperation;
    }

    @Override
    public void run(){
        while (true) {
            System.out.println("[Consumer] Rufe Kuchenliste ab. . .");
            VerwaltbarerKuchen[] kuchenListe = kuchenOperation.auflisten();

            if(kuchenListe.length == 0){
                System.out.println("[Consumer] Keine Kuchen vorhanden");
                continue;
            }
            System.out.println("[Consumer] " + kuchenListe.length + "Kuchen gefunden.");

            int zufallsIndex = random.nextInt(kuchenListe.length);

            VerwaltbarerKuchen ausgewaehlterKuchen = kuchenListe[zufallsIndex];

            System.out.println("[Consumer] Waehle Kuchen mit Fachenummer " + ausgewaehlterKuchen.getFachnummer());


            boolean erfolgreich = kuchenOperation.loeschen(ausgewaehlterKuchen);

            if (erfolgreich){
                System.out.println("[Consumer] Kuchen erfolgreich geloescht.");
            }else {
                System.out.println("[Consumer] Loeschen error");
            }
        }
    }
}
