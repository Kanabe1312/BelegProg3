
package ui;

import events.CLIEventManager;
import events.commands.AddKuchenEvent;
import events.commands.DeleteKuchenEvent;
import events.commands.GetKuchenEvent;
import events.commands.UpdateInspektionsdatumEvent;
import verwaltung.Hersteller;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Collections;
import java.util.Date;
import java.util.Scanner;

public class CLI {

    private final Scanner scanner;
    private final CLIEventManager eventManager;
    private final Hersteller hersteller;

    private boolean running;

    public CLI(CLIEventManager eventManager, Hersteller hersteller) {
        this.scanner = new Scanner(System.in);
        this.eventManager = eventManager;
        this.hersteller = hersteller;
        this.running = true;
    }

    public void start() {
        System.out.println("Willkommen zur Kuchenverwaltung!");
        System.out.println("Befehle: :c | :r | :u | :d | :x");

        while (running) {
            System.out.print("\n> ");
            String command = scanner.nextLine().trim();

            switch (command) {
                case ":c" -> insertKuchen();
                case ":r" -> showKuchen();
                case ":u" -> updateKuchen();
                case ":d" -> deleteKuchen();
                case ":x" -> running = false;
                default -> System.out.println("Unbekannter Befehl.");
            }
        }

        System.out.println("Programm beendet.");
    }

    private void insertKuchen() {
        try {
            System.out.print("Preis: ");
            BigDecimal preis = new BigDecimal(
                    scanner.nextLine().trim().replace(",", ".")
            );

            System.out.print("Naehrwert: ");
            int naehrwert = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Haltbarkeit in Stunden: ");
            long haltbarkeit = Long.parseLong(scanner.nextLine().trim());

            System.out.print("Obstsorte: ");
            String obstsorte = scanner.nextLine().trim();

            if (obstsorte.isEmpty() || preis.signum() <= 0
                    || naehrwert < 0 || haltbarkeit <= 0) {
                System.out.println("Ungueltige Eingabe.");
                return;
            }

            eventManager.notifyListeners(
                    new AddKuchenEvent(hersteller, Collections.emptyList(), naehrwert,
                            Duration.ofHours(haltbarkeit), preis, obstsorte
                    )
            );

        } catch (NumberFormatException e) {
            System.out.println("Bitte gueltige Zahlen eingeben.");
        }
    }

    private void showKuchen() {
        eventManager.notifyListeners(new GetKuchenEvent());
    }

    private void updateKuchen() {
        try {
            System.out.print("Fachnummer: ");
            int fachnummer = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Inspektionsdatum (TT.MM.JJJJ): ");
            String input = scanner.nextLine().trim();

            SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy");
            format.setLenient(false);

            Date datum = format.parse(input);

            eventManager.notifyListeners(
                    new UpdateInspektionsdatumEvent(fachnummer, datum)
            );

        } catch (NumberFormatException | ParseException e) {
            System.out.println("Ungueltige Eingabe.");
        }
    }

    private void deleteKuchen() {
        try {
            System.out.print("Fachnummer: ");
            int fachnummer = Integer.parseInt(scanner.nextLine().trim());

            eventManager.notifyListeners(
                    new DeleteKuchenEvent(fachnummer)
            );

        } catch (NumberFormatException e) {
            System.out.println("Bitte eine gueltige Fachnummer eingeben.");
        }
    }
}
