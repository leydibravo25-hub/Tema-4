package com.leydisystems.shapesp.controller;

import com.leydisystems.shapesp.classes.Circle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CircleController {

    @FXML
    private ListView<String> lvDatos;

    @FXML
    private TextField tfRadius;

    @FXML
    void goAdd(ActionEvent event) {
        if (tfRadius.getText().isEmpty()) {
            lvDatos.getItems().add("⚠ Enter radius!");
            return;
        }

        try {
            double radius = Double.parseDouble(tfRadius.getText());

            Circle c = new Circle(radius);

            lvDatos.getItems().add(c.showResult());

            tfRadius.clear();

        } catch (Exception e) {
            lvDatos.getItems().add("⚠ Invalid number!");
        }

    }

    @FXML
    void goBack(ActionEvent event) throws Exception{
        Stage stage = (Stage) tfRadius.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(
                getClass().getResource("/com/leydisystems/shapesp/menu-view.fxml")
        )));
    }

    }

