import domainLogic.HerstellerImpl;
import domainLogic.KuchenOperation;
import kuchen.Kuchen;
import simulation1.Consumer;
import simulation1.Producer;
import verwaltung.Hersteller;

import java.time.chrono.ThaiBuddhistEra;

public class Simulation1 {

    public static void main(String[] args){


        if (args.length != 1) {
            System.out.println("Bitte Kapazitaet als Argument angeben.");
            return;
        }

        int kapazitaet;

        try {
            kapazitaet = Integer.parseInt(args[0]);

            if( kapazitaet < 0){
                System.out.println("Kapazitaet darf nicht negativ sein!");
                return;
            }
        }catch (NumberFormatException e){
            System.out.println("ungueltige Kapazitaet.");
            return;
        }

        KuchenOperation kuchenOperation = new KuchenOperation(kapazitaet);
        Hersteller hersteller = new HerstellerImpl("Alice");

        kuchenOperation.herstellerEinfuegen(hersteller);

        Producer producer = new Producer(kuchenOperation,hersteller);
        Consumer consumer = new Consumer(kuchenOperation);

        System.out.println("Simulation 1 gestartet.");
        System.out.println("Kapazitaet: " + kapazitaet);

        producer.start();
        consumer.start();
    }
}
