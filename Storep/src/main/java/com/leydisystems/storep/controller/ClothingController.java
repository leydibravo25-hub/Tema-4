package com.leydisystems.storep.controller;

import com.leydisystems.storep.classes.Clothing;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ClothingController {

    @FXML
    private ListView<String> lvDatos;

    @FXML
    private TextField tfName;

    @FXML
    private TextField tfPrice;

    @FXML
    void goAdd(ActionEvent event) {
        if (tfName.getText().isEmpty() || tfPrice.getText().isEmpty()) {
            lvDatos.getItems().add(" Fill all fields!");
            return;
        }

        try {
            String name = tfName.getText();
            double price = Double.parseDouble(tfPrice.getText());

            Clothing p = new Clothing(name, price);

            lvDatos.getItems().add(p.showInfo());

            tfName.clear();
            tfPrice.clear();

        } catch (Exception e) {
            lvDatos.getItems().add("Invalid data!");
        }

    }

    @FXML
    void goBack(ActionEvent event) throws Exception{
        Stage stage = (Stage) tfName.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(
                getClass().getResource("/com/leydisystems/storep/menu-view.fxml")
        )));
    }

}
