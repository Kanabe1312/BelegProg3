
import domainLogic.HerstellerImpl;
import domainLogic.KuchenOperation;
import events.CLIEventManager;
import handlers.CLIEventHandler;
import services.CLICommandServiceImpl;
import services.CLIQueryServiceImpl;
import ui.CLI;

public class Main {

    public static void main(String[] args) {

        // Geschaeftslogik initialisieren
        int kapazitaet = 10;

        if (args.length > 0) {
            try {
                kapazitaet = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Ungueltige Kapazitaet.");
                return;
            }
        }

        KuchenOperation kuchenOperation =
                new KuchenOperation(kapazitaet);

        // Standard-Hersteller registrieren
        HerstellerImpl hersteller = new HerstellerImpl("Alice");
        kuchenOperation.herstellerEinfuegen(hersteller);

        // Services initialisieren
        CLICommandServiceImpl commandService =
                new CLICommandServiceImpl(kuchenOperation);

        CLIQueryServiceImpl queryService =
                new CLIQueryServiceImpl(kuchenOperation);

        // Event-System initialisieren
        CLIEventManager eventManager = new CLIEventManager();

        CLIEventHandler eventHandler =
                new CLIEventHandler(commandService, queryService);

        eventManager.addListener(eventHandler);

        // CLI starten
        CLI cli = new CLI(eventManager, hersteller);
        cli.start();
    }
}
