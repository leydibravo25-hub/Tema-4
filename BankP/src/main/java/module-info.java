module com.leydisystems.bankp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.leydisystems.bankp to javafx.fxml;
    opens com.leydisystems.bankp.controller to javafx.fxml;
    exports com.leydisystems.bankp;
}