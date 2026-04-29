package com.leydisystems.shapesp.controller;

import com.leydisystems.shapesp.classes.Rectangle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RectangleController {

    @FXML
    private ListView<String> lvDatos;

    @FXML
    private TextField tfHeigth;

    @FXML
    private TextField tfWidth;

    @FXML
    void goAdd(ActionEvent event) {
        if (tfWidth.getText().isEmpty() || tfHeigth.getText().isEmpty()) {
            lvDatos.getItems().add(" Fill all fields!");
            return;
        }

        try {
            double w = Double.parseDouble(tfWidth.getText());
            double h = Double.parseDouble(tfHeigth.getText());

            Rectangle r = new Rectangle(w, h);

            lvDatos.getItems().add(r.showResult());

            tfWidth.clear();
            tfHeigth.clear();

        } catch (Exception e) {
            lvDatos.getItems().add("⚠ Invalid numbers!");
        }

    }

    @FXML
    void goBack(ActionEvent event) throws Exception {
        Stage stage = (Stage) tfWidth.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(
                getClass().getResource("/com/leydisystems/shapesp/menu-view.fxml")
        )));

    }

}
