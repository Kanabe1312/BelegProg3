
package handlers;

import events.CLIEvent;
import events.CLIEventListener;
import events.commands.AddKuchenEvent;
import events.commands.DeleteKuchenEvent;
import events.commands.GetKuchenEvent;
import events.commands.UpdateInspektionsdatumEvent;
import kuchen.Obstkuchen;
import services.CLICommandService;
import services.CLIQueryService;

public class CLIEventHandler implements CLIEventListener {

    private final CLICommandService commandService;
    private final CLIQueryService queryService;

    public CLIEventHandler(CLICommandService commandService,
                           CLIQueryService queryService) {
        this.commandService = commandService;
        this.queryService = queryService;
    }
    //QUELLE : OpenAI Gpt-6,09.11.2026
    @Override
    public void onEvent(CLIEvent event) {

        if (event instanceof AddKuchenEvent addEvent) {

            boolean result = commandService.addKuchen(addEvent.getHersteller(), addEvent.getAllergene(),
                    addEvent.getNaehrwert(), addEvent.getHaltbarkeit(), addEvent.getPreis(), addEvent.getObstsorte()
            );

            if (result) {
                System.out.println("Kuchen erfolgreich eingefuegt.");
            } else {
                System.out.println("Kuchen konnte nicht eingefuegt werden.");
            }

        } else if (event instanceof GetKuchenEvent) {

            var kuchenListe = queryService.getKuchen();

            if (kuchenListe.length == 0) {
                System.out.println("Keine Kuchen vorhanden.");
                return;
            }

            for (var kuchen : kuchenListe) {
                Obstkuchen obstkuchen = (Obstkuchen) kuchen;

                System.out.println(
                        "Fachnummer: " + kuchen.getFachnummer() + " | Obstsorte: " + obstkuchen.getObstsorte()
                                + " | Preis: " + kuchen.getPreis() + " | Inspektionsdatum: " + kuchen.getInspektionsdatum()
                );
            }

        } else if (event instanceof UpdateInspektionsdatumEvent updateEvent) {

            boolean result = commandService.updateInspektionsdatum(
                    updateEvent.getFachnummer(),
                    updateEvent.getDatum()
            );

            if (result) {
                System.out.println("Inspektionsdatum erfolgreich geaendert.");
            } else {
                System.out.println("Kuchen nicht gefunden oder Datum ungueltig.");
            }

        } else if (event instanceof DeleteKuchenEvent deleteEvent) {

            boolean result = commandService.deleteKuchen(
                    deleteEvent.getFachnummer()
            );

            if (result) {
                System.out.println("Kuchen erfolgreich geloescht.");
            } else {
                System.out.println("Kuchen nicht gefunden.");
            }
        }
    }
    //QUELLE ENDE
}
