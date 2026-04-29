package com.leydisystems.bankp.controller;

import com.leydisystems.bankp.classes.CheckingAccount;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CheckingController {

    @FXML
    private ListView<String> lvDatos;

    @FXML
    private TextField tfBalance;

    @FXML
    private TextField tfOwner;

    @FXML
    void goAdd(ActionEvent event) {
        if (tfOwner.getText().isEmpty() || tfBalance.getText().isEmpty()) {
            lvDatos.getItems().add(" Fill all fields!");
            return;
        }

        try {
            String owner = tfOwner.getText();
            double balance = Double.parseDouble(tfBalance.getText());

            CheckingAccount acc = new CheckingAccount(owner, balance);

            lvDatos.getItems().add(acc.showInfo());

            tfOwner.clear();
            tfBalance.clear();

        } catch (Exception e) {
            lvDatos.getItems().add(" Invalid data!");
        }

    }

    @FXML
    void goBack(ActionEvent event) throws Exception{
        Stage stage = (Stage) tfOwner.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(
                getClass().getResource("/com/leydisystems/bankp/menu-view.fxml")
        )));

    }

}
