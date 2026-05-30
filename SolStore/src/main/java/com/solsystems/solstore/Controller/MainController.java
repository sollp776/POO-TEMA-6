package com.solsystems.solstore.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.Objects;

public class MainController {

    @FXML
    private PasswordField pfPass;

    @FXML
    private TextField tfUser;


    @FXML
    void onEnter(ActionEvent event) {
        String user = tfUser.getText();
        String password = pfPass.getText();
        if (user.equals("SOL&JOS") && password.equals("2901")) {
            try {
                Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/com/solsystems/solstore/inventario-view.fxml")));
                Stage stage = new Stage();
                stage.setScene(new Scene(root));
                stage.setTitle("MAKEUP STORE");
                stage.show();
                Stage login = (Stage) ((Button)
                        event.getSource())
                        .getScene()
                        .getWindow();
                login.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {

            Alert alert =
                    new Alert(
                            Alert.AlertType.ERROR);

            alert.setTitle("Error");

            alert.setHeaderText(null);

            alert.setContentText(
                    "Incorrect username or password");

            alert.showAndWait();

        }

    }
}
