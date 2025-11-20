package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import models.*;

public class FormularioController {

    @FXML private TextField txtNombre, txtSerie, txtEnergia, txtExtra;
    @FXML private Label lblExtra;
    @FXML private RadioButton rbDomestico, rbIndustrial;
    @FXML private ToggleGroup tipoGroup;
    @FXML private VBox panelExtra;

    private Robot resultado = null;

    @FXML
    public void initialize() {
      
        tipoGroup.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
            if (rbDomestico.isSelected()) {
                lblExtra.setText("Cant. Tareas:");
            } else {
                lblExtra.setText("Carga Máx (kg):");
            }
        });
    }

    public void setEntidad(Robot robot) {
        txtNombre.setText(robot.getNombre());
        txtSerie.setText(String.valueOf(robot.getNumeroSerie()));
        txtEnergia.setText(String.valueOf(robot.getNivelEnergia()));

        if (robot instanceof RobotDomestico) {
            rbDomestico.setSelected(true);
            txtExtra.setText(String.valueOf(((RobotDomestico) robot).getCantTareas()));
        } else {
            rbIndustrial.setSelected(true);
            txtExtra.setText(String.valueOf(((RobotIndustrial) robot).getCargaMaxima()));
        }
      
        rbDomestico.setDisable(true);
        rbIndustrial.setDisable(true);
    }

    public Robot getEntidad() {
        return resultado;
    }

    @FXML
    private void onGuardar() {
        try {
            String nombre = txtNombre.getText();
            int serie = Integer.parseInt(txtSerie.getText());
            int energia = Integer.parseInt(txtEnergia.getText());
            
            if (rbDomestico.isSelected()) {
                int tareas = Integer.parseInt(txtExtra.getText());
                resultado = new RobotDomestico(nombre, energia, serie, tareas);
            } else {
                double carga = Double.parseDouble(txtExtra.getText());
                resultado = new RobotIndustrial(nombre, energia, serie, carga);
            }

          
            Stage stage = (Stage) txtNombre.getScene().getWindow();
            stage.close();

        } catch (NumberFormatException e) {
            mostrarAlerta("Los campos numéricos no son válidos.");
        } catch (DatosInvalidosException e) {
            mostrarAlerta(e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        resultado = null;
        Stage stage = (Stage) txtNombre.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setContentText(msg);
        a.show();
    }
}