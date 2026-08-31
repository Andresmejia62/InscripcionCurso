package com.example.inscripcioncurso;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class InscripcionApplication {

    @FXML
    private TextField txtNombre;

    @FXML
    private ComboBox<String> cmbCurso;

    @FXML
    private ComboBox<String> cbCurso;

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
    private void Inicializar() {

        ComboBox<String> combo = cmbCurso != null ? cmbCurso : cbCurso;

        if (combo != null && combo.getItems().isEmpty()) {
            combo.getItems().setAll("Programacion", "Inteligencia Artificial", "Redes");
        }
        if (lstTemas != null && lstTemas.getItems().isEmpty()) {
            lstTemas.getItems().setAll("Programacion", "Inteligencia Artificial", "Redes");
        }
    }

    @FXML
    private void GuardarInscripcion() {
        String nombre = txtNombre != null ? txtNombre.getText() : "";
        String curso = obtenerCurso();
        String temas = lstTemas != null && lstTemas.getSelectionModel() != null
                ? String.join(", ", lstTemas.getSelectionModel().getSelectedItems())
                : "";
        if (temas == null || temas.isBlank()) {
            temas = "No seleccionado";
        }

        String modalidad = "No seleccionada";
        if (CkPresencial != null && CkPresencial.isSelected()) {
            modalidad = "Presencial";
        } else if (CkVirtual != null && CkVirtual.isSelected()) {
            modalidad = "Virtual";
        } else if (CkHibrida != null && CkHibrida.isSelected()) {
            modalidad = "Híbrida";
        }

        String materiales = btMaterial != null && btMaterial.isSelected() ? "Sí" : "No";
        String certificado = btCertificado != null && btCertificado.isSelected() ? "Sí" : "No";
        String notificaciones = btNotificaciones != null && btNotificaciones.isSelected() ? "Sí" : "No";

        String mensaje = "Nombre: " + nombre + "\n"
                + "Curso: " + curso + "\n"
                + "Temas: " + temas + "\n"
                + "Modalidad: " + modalidad + "\n"
                + "Materiales: " + materiales + "\n"
                + "Certificado: " + certificado + "\n"
                + "Notificaciones: " + notificaciones;

        MostrarInscripcion(mensaje);
    }

    private void MostrarInscripcion(String mensaje) {
        if (txtArea != null) {
            txtArea.setText(mensaje);
        }
    }

    @FXML
    private void OnhelloBottomtonClick() {
        GuardarInscripcion();
    }

    private String obtenerCurso() {
        ComboBox<String> combo = cmbCurso != null ? cmbCurso : cbCurso;
        return combo != null && combo.getValue() != null ? combo.getValue() : "No seleccionado";
    }
}

