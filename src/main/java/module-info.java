module com.example.colaborativo {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.colaborativo to javafx.fxml;
    exports com.example.colaborativo;
}