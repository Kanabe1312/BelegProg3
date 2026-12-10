
import domainLogic.KuchenOperation;
import domainLogic.HerstellerImpl;
import verwaltung.Hersteller;
import simulation3.Producer;
import simulation3.Consumer;
import simulation3.Inspector;
import simulation3.StateObserver;

public class Simulation3 {

    public static void main(String[] args) {

        if (args.length != 3) {
            System.out.println("Usage: Simulation3 <kapazitaet> <anzahlThreads> <intervallMillis>");
            return;
        }

        int kapazitaet;
        int anzahlThreads;
        long intervall;

        try {
            kapazitaet = Integer.parseInt(args[0]);
            anzahlThreads = Integer.parseInt(args[1]);
            intervall = Long.parseLong(args[2]);

        } catch (NumberFormatException e) {
            System.out.println("Bitte gültige Zahlen eingeben.");
            return;
        }

        if (kapazitaet <= 0 || anzahlThreads < 0 || intervall <= 0) {
            System.out.println("Ungültige Parameter.");
            return;
        }

        KuchenOperation kuchenOperation = new KuchenOperation(kapazitaet);

        Hersteller hersteller = new HerstellerImpl("Alice");
        kuchenOperation.herstellerEinfuegen(hersteller);

        for (int i = 1; i <= anzahlThreads; i++) {
            new Producer(i, kuchenOperation, hersteller).start();
        }

        for (int i = 1; i <= anzahlThreads; i++) {
            new Consumer(i, kuchenOperation).start();
        }

        for (int i = 1; i <= anzahlThreads; i++) {
            new Inspector(i, kuchenOperation).start();
        }
        new StateObserver(kuchenOperation, intervall).start();
    }
}
