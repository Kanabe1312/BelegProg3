
import domainLogic.HerstellerImpl;
import domainLogic.KuchenOperation;
import simulation2.ConsoleObserver;
import simulation2.Consumer;
import simulation2.Producer;
import verwaltung.Hersteller;

public class Simulation2 {

    public static void main(String[] args) {

        if (args.length != 2) {
            System.out.println("Bitte Kapazitaet und Anzahl der Threads angeben.");
            return;
        }

        int kapazitaet;
        int anzahlThreads;

        try {
            kapazitaet = Integer.parseInt(args[0]);
            anzahlThreads = Integer.parseInt(args[1]);

            if (kapazitaet < 0 || anzahlThreads < 0) {
                System.out.println("Kapazitaet und Thread-Anzahl duerfen nicht negativ sein.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Ungueltige Argumente.");
            return;
        }

        KuchenOperation kuchenOperation = new KuchenOperation(kapazitaet);

        Hersteller hersteller = new HerstellerImpl("Alice");
        kuchenOperation.herstellerEinfuegen(hersteller);

        ConsoleObserver observer = new ConsoleObserver();
        kuchenOperation.addObserver(observer);

        System.out.println("Simulation 2 gestartet.");
        System.out.println("Kapazitaet: " + kapazitaet);
        System.out.println("Producer: " + anzahlThreads);
        System.out.println("Consumer: " + anzahlThreads);

        for (int i = 1; i <= anzahlThreads; i++) {

            Producer producer = new Producer(kuchenOperation, hersteller, i);

            Consumer consumer = new Consumer(kuchenOperation, i);

            producer.start();
            consumer.start();
        }
    }
}
