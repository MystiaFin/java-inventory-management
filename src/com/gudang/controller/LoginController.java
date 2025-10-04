package com.gudang.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField txtUser;

    @FXML
    private PasswordField txtPass;

    @FXML
    private Label lblStatus;

    @FXML
    private void loginAction(ActionEvent event) {
        String username = txtUser.getText();
        String password = txtPass.getText();

        if ("admin".equals(username) && "123".equals(password)) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/Menu.fxml"));
                Scene scene = new Scene(loader.load(), 300, 200);

                Stage stage = (Stage) txtUser.getScene().getWindow();
                stage.setScene(scene);
                stage.setTitle("Menu Utama");
                stage.show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            lblStatus.setText("Login gagal!");
        }
    }
}
