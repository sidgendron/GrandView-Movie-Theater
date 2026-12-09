package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.champlain.prog2.grandviewmovietheater.Model.*;

public class CreateAccountController {
    @FXML
    private TextField aNameTextField;

    @FXML
    private TextField aEmailTextField;

    @FXML
    private TextField aPhoneNumberTextField;

    @FXML
    private PasswordField aPasswordField;

    @FXML
    protected void onCreateAccountButtonClick() {
        String name = this.aNameTextField.getText().trim();
        String email = this.aEmailTextField.getText().trim();
        String phoneNumber = this.aPhoneNumberTextField.getText().trim();
        String password = this.aPasswordField.getText();

        try {
            if (name.isEmpty() || email.isEmpty() || phoneNumber.isEmpty() || password.isBlank()) {
                throw new IllegalArgumentException("All the fields must be filled.");
            }

            UserList userList = UserList.getUserList();

            Customer newCustomer = new Customer(userList.getNewUserId(), name, email, password, phoneNumber);

            userList.addUser(newCustomer);

            Alert successfulAccountCreationAlert = new Alert(Alert.AlertType.INFORMATION, "Your account was successfully created!");
            successfulAccountCreationAlert.showAndWait();

            this.clearInputFields();

            Stage stage = (Stage) this.aNameTextField.getScene().getWindow();
            stage.close();
        } catch (IllegalArgumentException e) {
            handleInputError(e);
        }
    }

    private void handleInputError(IllegalArgumentException pException) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR, "Entered invalid data: " + pException.getMessage());
        errorAlert.showAndWait();
    }

    private void clearInputFields() {
        this.aNameTextField.clear();
        this.aEmailTextField.clear();
        this.aPhoneNumberTextField.clear();
        this.aPasswordField.clear();
    }

    @FXML
    protected void onCancelButtonClick() {
        closeCreateAccountView();
    }

    @FXML
    protected void onLoginButtonClick() {
        closeCreateAccountView();
    }
    
    private void closeCreateAccountView() {
        Stage stage = (Stage) this.aNameTextField.getScene().getWindow();
        stage.close();
    }
}
