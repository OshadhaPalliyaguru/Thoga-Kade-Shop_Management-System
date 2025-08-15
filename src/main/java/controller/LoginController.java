package controller;

import com.jfoenix.controls.JFXPasswordField;
import com.jfoenix.controls.JFXTextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    public JFXPasswordField passwordTxt;
    public Button loginbtn;
    public JFXTextField usernameTxt;



    public void login(ActionEvent actionEvent) {
        Stage dashboardstage = new Stage();
        try {
            dashboardstage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/dashboardUi.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        dashboardstage.show();
    }
}
