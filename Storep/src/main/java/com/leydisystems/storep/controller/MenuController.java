package com.leydisystems.storep.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    void goToClothing(ActionEvent event) throws Exception  {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/leydisystems/storep/clothing-view.fxml")
        );

        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.show();

    }

    @FXML
    void goToElectronics(ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/leydisystems/storep/electronics-view.fxml")
        );

        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.show();

    }

}
