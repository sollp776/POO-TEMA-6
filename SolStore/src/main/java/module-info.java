module com.solsystems.solstore {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.solsystems.solstore to javafx.fxml;
    opens com.solsystems.solstore.Controller to javafx.fxml;
    opens com.solsystems.solstore.Entity to javafx.base;
    exports com.solsystems.solstore;
}