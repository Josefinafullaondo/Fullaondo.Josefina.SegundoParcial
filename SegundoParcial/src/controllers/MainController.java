package controllers;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.*;

public class MainController {

    @FXML private ListView<Robot> listViewRobots;
    private GestorRobots gestor;
    private ObservableList<Robot> listaObservable;

    public void initialize() {
        gestor = new GestorRobots();
        actualizarLista();
    }

    private void actualizarLista() {
      
        listaObservable = FXCollections.observableArrayList(gestor.getInventarioGlobal());
        listViewRobots.setItems(listaObservable);
    }

    @FXML
    private void onAgregar() {
        Robot nuevoRobot = abrirFormulario(null);
        if (nuevoRobot != null) {
            try {
                gestor.agregarRobot(nuevoRobot);
                actualizarLista();
            } catch (RobotDuplicadoException e) {
                mostrarAlerta("Error", e.getMessage());
            }
        }
    }

    @FXML
    private void onModificar() {
        Robot seleccionado = listViewRobots.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta("Aviso", "Seleccione un robot para modificar.");
            return;
        }

        Robot robotEditado = abrirFormulario(seleccionado);
        if (robotEditado != null) {
            try {
                gestor.modificarRobot(seleccionado, robotEditado);
                actualizarLista();
            } catch (RobotDuplicadoException e) {
                mostrarAlerta("Error", e.getMessage());
            }
        }
    }

    @FXML
    private void onEliminar() {
        Robot seleccionado = listViewRobots.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            gestor.eliminarRobot(seleccionado);
            actualizarLista();
        }
    }

    @FXML
    private void onVerBajaEnergia() {
        try {
         
            List<Robot> bajaEnergia = gestor.getInventarioGlobal().stream()
                    .filter(r -> r.getNivelEnergia() < 20)
                    .collect(Collectors.toList());

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/BajaEnergiaView.fxml"));
            Parent root = loader.load();
            
            BajaEnergiaController controller = loader.getController();
            controller.initAttributes(bajaEnergia, gestor);

            Stage stage = new Stage();
            stage.setTitle("Robots con Baja Energía");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Robot abrirFormulario(Robot robotAEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/FormView.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();
            if (robotAEditar != null) {
                controller.setEntidad(robotAEditar);
            }

            Stage stage = new Stage();
            stage.setTitle(robotAEditar == null ? "Nuevo Robot" : "Editar Robot");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();

            return controller.getEntidad();

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void mostrarAlerta(String titulo, String contenido) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setContentText(contenido);
        alert.showAndWait();
    }
}