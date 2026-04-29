package com.leydisystems.shapesp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    void goToCircle(ActionEvent event) throws Exception{
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/leydisystems/shapesp/circle-view.fxml")
        );

        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.show();

    }

    @FXML
    void goToRectangle(ActionEvent event)throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/leydisystems/shapesp/rectangle-view.fxml")
        );

        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.show();

    }

}
