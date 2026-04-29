package com.leydisystems.vehiclep.controller;

import com.leydisystems.vehiclep.classes.Car;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CarController {

    @FXML
    private ListView<String> lvDatos;

    @FXML
    private TextField tfBrand;

    @FXML
    private TextField tfDoors;

    @FXML
    private TextField tfSpeed;

    @FXML
    void goAdd(ActionEvent event) {
        // Validate empty fields
        if (tfBrand.getText().isEmpty() || tfSpeed.getText().isEmpty() || tfDoors.getText().isEmpty()) {
            lvDatos.getItems().add(" Please fill all fields!");
            return;
        }

        try {
            String brand = tfBrand.getText();
            int speed = Integer.parseInt(tfSpeed.getText());
            int doors = Integer.parseInt(tfDoors.getText());

            // Polymorphism
            Car car = new Car(brand, speed, doors);

            lvDatos.getItems().add(car.showInfo());

            // Clear fields
            tfBrand.clear();
            tfSpeed.clear();
            tfDoors.clear();

        } catch (NumberFormatException e) {
            lvDatos.getItems().add(" Invalid numbers!");
        }

    }

    @FXML
    void goBack(ActionEvent event)throws Exception {
        Stage stage = (Stage) tfBrand.getScene().getWindow();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/com/leydisystems/vehiclep/menu-view.fxml"))));
    }

    }

