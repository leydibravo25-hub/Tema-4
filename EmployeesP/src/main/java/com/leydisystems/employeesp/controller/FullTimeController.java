package com.leydisystems.employeesp.controller;

import com.leydisystems.employeesp.classes.FullTimeEmployee;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class FullTimeController {

    @FXML
    private ListView<String> lvDatos;

    @FXML
    private TextField tfName;

    @FXML
    private TextField tfSalary;

    @FXML
    void goAdd(ActionEvent event) {
        if (tfName.getText().isEmpty() || tfSalary.getText().isEmpty()) {
            lvDatos.getItems().add("⚠ Fill all fields!");
            return;
        }

        try {
            String name = tfName.getText();
            double salary = Double.parseDouble(tfSalary.getText());

            FullTimeEmployee emp = new FullTimeEmployee(name, salary);

            lvDatos.getItems().add(emp.showInfo());

            tfName.clear();
            tfSalary.clear();

        } catch (Exception e) {
            lvDatos.getItems().add("⚠ Invalid data!");
        }

    }

    @FXML
    void goBack(ActionEvent event) throws Exception {
        Stage stage = (Stage) tfName.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(
                getClass().getResource("/com/leydisystems/employeesp/menu-view.fxml")
        )));

    }

}
