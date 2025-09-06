module com.taller.infra {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.taller.infra to javafx.fxml;
    exports com.taller.infra;
}