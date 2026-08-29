package com.example.inscripcioncurso;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import javax.swing.*;

public class InscripcionApplication {

    @FXML
    private TextField txtNombre;

    @FXML
    private ComboBox<String> cmbCurso;

    @FXML
    private ListView<String> lstTemas;

    @FXML
    private CheckBox btMaterial;

    @FXML
    private CheckBox btCertificado;

    @FXML
    private CheckBox btNotificaciones;

    @FXML
    private CheckBox CkPresencial;

    @FXML
    private CheckBox CkVirtual;

    @FXML
    private CheckBox CkHibrida;

    @FXML
    private Button btRegistrar;

    @FXML
    private TextArea txtArea;

    
    @FXML 
    private void GuardarInscripcion() {
        String nombre = txtNombre.getText();
        String curso = cmbCurso.getValue();
        String temas = String.join(", ", lstTemas.getSelectionModel().getSelectedItems());
        String modalidad = "";
        if (CkPresencial.isSelected()) {
            modalidad = "Presencial";
        } else if (CkVirtual.isSelected()) {
            modalidad = "Virtual";
        } else if (CkHibrida.isSelected()) {
            modalidad = "Híbrida";
        }

        String materiales = btMaterial.isSelected() ? "Sí" : "No";
        String certificado = btCertificado.isSelected() ? "Sí" : "No";
        String notificaciones = btNotificaciones.isSelected() ? "Sí" : "No";

        String mensaje = "Nombre: " + nombre + "\n" +
                "Curso: " + curso + "\n" +
                "Temas: " + temas + "\n" +
                "Modalidad: " + modalidad + "\n" +
                "Materiales: " + materiales + "\n" +
                "Certificado: " + certificado + "\n" +
                "Notificaciones: " + notificaciones;

    }

}
