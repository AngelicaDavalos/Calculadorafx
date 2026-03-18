module utez.edu.mx.operaciones {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens utez.edu.mx.operaciones to javafx.fxml;
    exports utez.edu.mx.operaciones;
}