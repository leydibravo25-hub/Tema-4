package com.leydisystems.employeesp.controller;

import com.leydisystems.employeesp.classes.PartTimeEmployee;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PartTimeController {

    @FXML
    private ListView<String> lvDatos;

    @FXML
    private TextField tfHours;

    @FXML
    private TextField tfName;

    @FXML
    private TextField tfRate;

    @FXML
    void goAdd(ActionEvent event) {
        if (tfName.getText().isEmpty() || tfHours.getText().isEmpty() || tfRate.getText().isEmpty()) {
            lvDatos.getItems().add("⚠ Fill all fields!");
            return;
        }

        try {
            String name = tfName.getText();
            int hours = Integer.parseInt(tfHours.getText());
            double rate = Double.parseDouble(tfRate.getText());

            PartTimeEmployee emp = new PartTimeEmployee(name, hours, rate);

            lvDatos.getItems().add(emp.showInfo());

            tfName.clear();
            tfHours.clear();
            tfRate.clear();

        } catch (Exception e) {
            lvDatos.getItems().add("⚠ Invalid data!");
        }

    }

    @FXML
    void goBack(ActionEvent event) throws Exception{
        Stage stage = (Stage) tfName.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/leydisystems/employeesp/menu-view.fxml")
        )));

    }

}
