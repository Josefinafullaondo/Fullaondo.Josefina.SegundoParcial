package controllers;

import java.io.File;
import java.io.IOException;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.stage.FileChooser;
import models.GestorRobots;
import models.Robot;

public class BajaEnergiaController {

    @FXML private ListView<Robot> listViewBaja;
    private List<Robot> listaFiltrada;
    private GestorRobots gestorRef;

    public void initAttributes(List<Robot> lista, GestorRobots gestor) {
        this.listaFiltrada = lista;
        this.gestorRef = gestor;
        listViewBaja.setItems(FXCollections.observableArrayList(lista));
    }

    @FXML
    private void onExportarCSV() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar reporte CSV");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos CSV", "*.csv"));
        File file = fileChooser.showSaveDialog(listViewBaja.getScene().getWindow());

        if (file != null) {
            try {
                gestorRef.exportarBajaEnergiaCSV(file.getAbsolutePath(), listaFiltrada);
                Alert a = new Alert(Alert.AlertType.INFORMATION);
                a.setContentText("Exportación exitosa.");
                a.show();
            } catch (IOException e) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("Error al guardar: " + e.getMessage());
                a.show();
            }
        }
    }
}