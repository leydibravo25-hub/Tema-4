package com.leydisystems.bankp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuController {

    @FXML
    void goToChecking(ActionEvent event) throws Exception{
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/leydisystems/bankp/checking-view.fxml")
        );

        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.show();

    }

    @FXML
    void goToSavings(ActionEvent event) throws Exception{
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/leydisystems/bankp/savings-view.fxml")
        );

        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.show();

    }

}
