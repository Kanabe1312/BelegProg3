
package gui.controller;

import gui.service.KuchenGuiService;
import domainLogic.VerwaltbarerKuchen;
import verwaltung.Hersteller;
import kuchen.Obstkuchen;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.concurrent.Task;
import javafx.scene.layout.GridPane;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Comparator;
import java.util.Date;
import java.util.Optional;

public class MainController {

    @FXML
    private TableView<VerwaltbarerKuchen> kuchenTable;

    @FXML
    private TableColumn<VerwaltbarerKuchen, Integer> fachnummerColumn;

    @FXML
    private TableColumn<VerwaltbarerKuchen, String> obstsorteColumn;

    @FXML
    private TableColumn<VerwaltbarerKuchen, String> kuchenHerstellerColumn;

    @FXML
    private TableColumn<VerwaltbarerKuchen, String> preisColumn;

    @FXML
    private TableColumn<VerwaltbarerKuchen, Date> inspektionsdatumColumn;

    @FXML
    private TableColumn<VerwaltbarerKuchen, Duration> haltbarkeitColumn;

    @FXML
    private TableView<Hersteller> herstellerTable;

    @FXML
    private TableColumn<Hersteller, String> herstellerNameColumn;

    private final KuchenGuiService service = new KuchenGuiService();

    @FXML
    public void initialize() {

        // Hersteller
        herstellerNameColumn.setCellValueFactory(
                data -> new ReadOnlyStringWrapper(
                        data.getValue().getName()
                )
        );

        // Fachnummer
        fachnummerColumn.setCellValueFactory(
                data -> new ReadOnlyObjectWrapper<>(
                        data.getValue().getFachnummer()
                )
        );

        // Obstsorte
        obstsorteColumn.setCellValueFactory(
                data -> new ReadOnlyStringWrapper(
                        ((Obstkuchen) data.getValue()).getObstsorte()
                )
        );

        // Hersteller des Kuchens
        kuchenHerstellerColumn.setCellValueFactory(
                data -> new ReadOnlyStringWrapper(
                        data.getValue().getHersteller().getName()
                )
        );

        // Preis
        preisColumn.setCellValueFactory(
                data -> new ReadOnlyStringWrapper(
                        data.getValue().getPreis() + " €"
                )
        );

        // Inspektionsdatum
        inspektionsdatumColumn.setCellValueFactory(
                data -> new ReadOnlyObjectWrapper<>(
                        data.getValue().getInspektionsdatum()
                )
        );

        inspektionsdatumColumn.setComparator(
                Comparator.nullsFirst(Date::compareTo)
        );

        inspektionsdatumColumn.setCellFactory(column ->
                new TableCell<>() {
                    @Override
                    protected void updateItem(Date date, boolean empty) {
                        super.updateItem(date, empty);

                        if (empty) {
                            setText(null);
                        } else if (date == null) {
                            setText("Noch nicht inspiziert");
                        } else {
                            setText(
                                    new SimpleDateFormat("dd.MM.yyyy HH:mm")
                                            .format(date)
                            );
                        }
                    }
                }
        );

        // Verbleibende Haltbarkeit
        haltbarkeitColumn.setCellValueFactory(
                data -> new ReadOnlyObjectWrapper<>(
                        data.getValue().getHaltbarkeit()
                )
        );

        haltbarkeitColumn.setCellFactory(column ->
                new TableCell<>() {
                    @Override
                    protected void updateItem(Duration duration, boolean empty) {
                        super.updateItem(duration, empty);

                        if (empty || duration == null) {
                            setText(null);
                        } else {
                            setText(duration.toDays() + " Tage");
                        }
                    }
                }
        );

        // Placeholder
        kuchenTable.setPlaceholder(
                new Label("Keine Kuchen vorhanden.")
        );

        herstellerTable.setPlaceholder(
                new Label("Keine Hersteller vorhanden.")
        );

        setupDragAndDrop();

        refreshTables();
    }

    private void refreshTables() {
        kuchenTable.getItems().setAll(service.getKuchen());
        herstellerTable.getItems().setAll(service.getHersteller());
    }

    @FXML
    private void handleAddHersteller() {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Hersteller hinzufügen");
        dialog.setHeaderText("Neuen Hersteller hinzufügen");
        dialog.setContentText("Name:");

        dialog.showAndWait().ifPresent(name -> {
            service.addHersteller(name);
            refreshTables();
        });
    }

    @FXML
    private void handleRemoveHersteller() {

        Hersteller selected =
                herstellerTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showMessage("Bitte zuerst einen Hersteller auswählen.");
            return;
        }

        service.removeHersteller(selected);
        refreshTables();
    }


    @FXML
    private void handleAddKuchen() {

        if (service.getHersteller().isEmpty()) {
            showMessage("Bitte zuerst einen Hersteller hinzufügen.");
            return;
        }

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Obstkuchen hinzufügen");
        dialog.setHeaderText("Daten des neuen Obstkuchens eingeben");

        ButtonType saveButton = new ButtonType(
                "Speichern",
                ButtonBar.ButtonData.OK_DONE
        );

        dialog.getDialogPane().getButtonTypes().addAll(
                saveButton,
                ButtonType.CANCEL
        );

        TextField obstsorteField = new TextField();
        TextField preisField = new TextField();
        TextField naehrwertField = new TextField();
        TextField haltbarkeitField = new TextField();

        ComboBox<Hersteller> herstellerBox = new ComboBox<>();
        herstellerBox.getItems().setAll(service.getHersteller());

        herstellerBox.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(Hersteller item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });

        herstellerBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Hersteller item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.addRow(0, new Label("Obstsorte:"), obstsorteField);
        grid.addRow(1, new Label("Hersteller:"), herstellerBox);
        grid.addRow(2, new Label("Preis (€):"), preisField);
        grid.addRow(3, new Label("Nährwert:"), naehrwertField);
        grid.addRow(4, new Label("Haltbarkeit (Tage):"), haltbarkeitField);

        dialog.getDialogPane().setContent(grid);

        Optional<ButtonType> result = dialog.showAndWait();

        if (result.isEmpty() || result.get() != saveButton) {
            return;
        }

        try {
            BigDecimal preis = new BigDecimal(
                    preisField.getText().replace(",", ".")
            );

            int naehrwert = Integer.parseInt(
                    naehrwertField.getText()
            );

            int haltbarkeit = Integer.parseInt(
                    haltbarkeitField.getText()
            );

            Hersteller hersteller = herstellerBox.getValue();
            String obstsorte = obstsorteField.getText();

            if (hersteller == null) {
                showMessage("Bitte einen Hersteller auswählen.");
                return;
            }

            Task<Boolean> task = new Task<>() {

                @Override
                protected Boolean call() {
                    return service.addObstkuchen(
                            hersteller,
                            obstsorte,
                            preis,
                            naehrwert,
                            haltbarkeit
                    );
                }
            };

            task.setOnSucceeded(event -> {

                if (!task.getValue()) {
                    showMessage(
                            "Kuchen konnte nicht eingefügt werden. Bitte Eingaben und Kapazität prüfen."
                    );
                }

                refreshTables();
            });

            task.setOnFailed(event -> {
                showMessage(
                        "Beim Einfügen ist ein Fehler aufgetreten: "
                                + task.getException().getMessage()
                );
            });

            Thread thread = new Thread(task, "Kuchen-Einfuegen");
            thread.setDaemon(true);
            thread.start();

        } catch (NumberFormatException exception) {
            showMessage("Bitte gültige Zahlen eingeben.");
        }
    }


    @FXML
    private void handleUpdateKuchen() {

        VerwaltbarerKuchen selected =
                kuchenTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showMessage("Bitte zuerst einen Kuchen auswählen.");
            return;
        }

        if (service.updateInspektionsdatum(selected)) {
            refreshTables();
        } else {
            showMessage("Inspektion konnte nicht aktualisiert werden.");
        }
    }

    @FXML
    private void handleRemoveKuchen() {

        VerwaltbarerKuchen selected =
                kuchenTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showMessage("Bitte zuerst einen Kuchen auswählen.");
            return;
        }

        service.removeObstkuchen(selected);
        refreshTables();
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Kuchenverwaltung");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void setupDragAndDrop() {

        kuchenTable.setRowFactory(table -> {

            TableRow<VerwaltbarerKuchen> row = new TableRow<>();

            row.setOnDragDetected(event -> {

                if (!row.isEmpty()) {

                    Dragboard dragboard = row.startDragAndDrop(
                            TransferMode.MOVE
                    );

                    ClipboardContent content = new ClipboardContent();

                    content.putString(
                            String.valueOf(row.getItem().getFachnummer())
                    );

                    dragboard.setContent(content);

                    event.consume();
                }
            });

            row.setOnDragOver(event -> {

                if (event.getGestureSource() != row
                        && event.getDragboard().hasString()
                        && !row.isEmpty()) {

                    event.acceptTransferModes(TransferMode.MOVE);
                }

                event.consume();
            });

            row.setOnDragDropped(event -> {

                Dragboard dragboard = event.getDragboard();

                boolean success = false;

                if (dragboard.hasString() && !row.isEmpty()) {

                    int fachnummer = Integer.parseInt(
                            dragboard.getString()
                    );

                    VerwaltbarerKuchen erster = service.getKuchen()
                            .stream()
                            .filter(k -> k.getFachnummer() == fachnummer)
                            .findFirst()
                            .orElse(null);

                    VerwaltbarerKuchen zweiter = row.getItem();

                    if (erster != null && zweiter != null) {

                        success = service.tauscheFachnummer(
                                erster,
                                zweiter
                        );

                        if (success) {
                            refreshTables();
                        }
                    }
                }

                event.setDropCompleted(success);
                event.consume();
            });

            return row;
        });
    }
}
