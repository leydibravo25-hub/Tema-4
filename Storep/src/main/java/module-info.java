module com.leydisystems.storep {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.leydisystems.storep to javafx.fxml;
    opens com.leydisystems.storep.controller to javafx.fxml;
    exports com.leydisystems.storep;
}