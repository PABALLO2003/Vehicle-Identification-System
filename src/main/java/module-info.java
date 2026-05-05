module com.example.groupassignment {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens com.example.groupassignment to javafx.fxml;
    exports com.example.groupassignment;
}