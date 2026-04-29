module com.leydisystems.shapesp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.leydisystems.shapesp to javafx.fxml;
    opens com.leydisystems.shapesp.controller to javafx.fxml;
    exports com.leydisystems.shapesp;
}