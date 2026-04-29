module com.leydisystems.vehiclep {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.leydisystems.vehiclep to javafx.fxml;
    opens com.leydisystems.vehiclep.controller to javafx.fxml;
    exports com.leydisystems.vehiclep;
}