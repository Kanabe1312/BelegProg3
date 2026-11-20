package simulation1;

import domainLogic.KuchenOperation;
import domainLogic.ObstkuchenImpl;
import kuchen.Allergen;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Collections;
import java.util.Random;

public class Producer extends Thread {


    private final KuchenOperation kuchenOperation;
    private final Hersteller hersteller;
    private final Random random = new Random();

    private final String[] obstsorten = {
            "Apfel", "Birne", "Kirsche", "Erdbeere", "Pflaume"
    };

    public Producer(KuchenOperation kuchenOperation, Hersteller hersteller) {
        this.kuchenOperation = kuchenOperation;
        this.hersteller = hersteller;
    }

    @Override
    public void run() {

        while(true){
            String obstsorte = obstsorten[random.nextInt(obstsorten.length)];
            int naehrwert = random.nextInt(400) + 100;

            Duration haltbarkeit = Duration.ofMillis(random.nextInt(48) + 1);

            BigDecimal price = BigDecimal.valueOf(random.nextInt(20) + 1);

            ObstkuchenImpl kuchen = new ObstkuchenImpl(hersteller,
                    Collections.<Allergen>emptyList(), naehrwert,
                    haltbarkeit, price, obstsorte, null
            );

            System.out.println("[Producer] Versucht "+ obstsorte + "einzufuegen. . .");

            boolean erfolgreich = kuchenOperation.einfugen(kuchen);

            if(erfolgreich){
                System.out.println("[Producer] Kuchen erfolgreich eingefuegt");
            }else {
                System.out.println("[Producer] Einfuegen error");
            }



        }

    }
}