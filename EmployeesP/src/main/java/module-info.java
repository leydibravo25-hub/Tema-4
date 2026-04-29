module com.leydisystems.employeesp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.leydisystems.employeesp to javafx.fxml;
    opens com.leydisystems.employeesp.controller to javafx.fxml;
    exports com.leydisystems.employeesp.controller;
    exports com.leydisystems.employeesp;
}