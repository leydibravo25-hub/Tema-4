package com.leydisystems.vehiclep.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    void goToCar(ActionEvent event) throws  Exception {
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/leydisystems/vehiclep/car-view.fxml"))));
        stage.show();

    }

    @FXML
    void goToMotorcycle(ActionEvent event) throws Exception {
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/leydisystems/vehiclep/motorcycle-view.fxml"))));
        stage.show();
    }
    {

    }

}
