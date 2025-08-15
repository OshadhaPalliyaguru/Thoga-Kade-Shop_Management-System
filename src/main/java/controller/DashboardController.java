package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class DashboardController {

    @FXML
    private Button customerbtn;

    @FXML
    private Button itemsbtn;

    @FXML
    void customer(ActionEvent event) {
    Stage cusStage = new Stage();
        try {
            cusStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/customerCRUDui.fxml"))));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        cusStage.show();
    }

    @FXML
    void items(ActionEvent event) {

    }

}
