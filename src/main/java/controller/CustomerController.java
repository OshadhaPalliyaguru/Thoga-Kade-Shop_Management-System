package controller;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableView;
import model.CustomerInfo;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class CustomerController implements Initializable {



    public Button refreshBtn;
    @FXML
    private Button addbtn;

    @FXML
    private JFXTextField addressTxt;

    @FXML
    private JFXComboBox<?> cityCombo;

    @FXML
    private TableView<?> cusTable;

    @FXML
    private JFXTextField customertxt;

    @FXML
    private DatePicker datePiker;

    @FXML
    private JFXTextField namrTxt;

    @FXML
    private JFXComboBox<?> provinceCombo;

    @FXML
    private JFXTextField salaryTxt;

    @FXML
    private JFXComboBox<String> titleCombo;

    @FXML
    void add(ActionEvent event) {

    }

    public void refresh(ActionEvent actionEvent) {

        ObservableList<CustomerInfo> customerInfos = FXCollections.observableArrayList();
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3307/thoga_kade_SMS", "root", "3690");
            String SQL = "Select * from customers";
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
            ResultSet resultSet = preparedStatement.executeQuery();

            while(resultSet.next()){
                CustomerInfo customerInfo = new CustomerInfo(
                        resultSet.getString("custId"),
                        resultSet.getString("title"),
                        resultSet.getString("name"),
                        resultSet.getDate("dob").toLocalDate(),
                        resultSet.getDouble("salary"),
                        resultSet.getString("address"),
                        resultSet.getString("city"),
                        resultSet.getString("province"),
                        resultSet.getString("postalcode")
                );

                customerInfos.add(customerInfo);
                System.out.println(customerInfo);

            }        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> title = FXCollections.observableArrayList(
                "Mr",
                "Ms",
                "Mrs"

        );
        titleCombo.setItems(title);
    }


}
