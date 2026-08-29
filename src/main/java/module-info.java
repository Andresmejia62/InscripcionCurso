module com.example.inscripcioncurso {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.inscripcioncurso to javafx.fxml;
    exports com.example.inscripcioncurso;
}