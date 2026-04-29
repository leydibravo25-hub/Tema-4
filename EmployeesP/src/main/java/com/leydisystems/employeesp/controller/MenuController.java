package com.leydisystems.employeesp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    void goToFullTime(ActionEvent event) throws Exception{
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(
                getClass().getResource("/com/leydisystems/employeesp/fulltime-view.fxml")
        )));
        stage.show();
    }

    @FXML
    void goToPartTime(ActionEvent event) throws Exception{
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(
                getClass().getResource("/com/leydisystems/employeesp/parttime-view.fxml")
        )));
        stage.show();

    }

}
