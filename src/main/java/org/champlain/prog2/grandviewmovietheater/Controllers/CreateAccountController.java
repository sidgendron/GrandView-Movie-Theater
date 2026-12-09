package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.champlain.prog2.grandviewmovietheater.Model.*;

/**
 * Represents the controller for the Create Account view.
 *
 * @author Sydney Gendron
 */
public class CreateAccountController {
    /**
     * Holds the TextField for the customer's name.
     */
    @FXML
    private TextField aNameTextField;

    /**
     * Holds the TextField for the customer's email.
     */
    @FXML
    private TextField aEmailTextField;

    /**
     * Holds the TextField for the customer's phone number.
     */
    @FXML
    private TextField aPhoneNumberTextField;

    /**
     * Holds the PasswordField for the customer's password.
     */
    @FXML
    private PasswordField aPasswordField;

    /**
     * Creates a new customer account using the information entered in the fields.
     * Displays an error if any of the entered information is invalid.
     */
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

    /**
     * Displays an error alert containing the input validation message.
     *
     * @param pException IllegalArgumentException for the error message.
     */
    private void handleInputError(IllegalArgumentException pException) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR, "Entered invalid data: " + pException.getMessage());
        errorAlert.showAndWait();
    }

    /**
     * Clears all the input fields in the form.
     */
    private void clearInputFields() {
        this.aNameTextField.clear();
        this.aEmailTextField.clear();
        this.aPhoneNumberTextField.clear();
        this.aPasswordField.clear();
    }

    /**
     * Closes the Create Account view and sends the user back to the previous page.
     */
    @FXML
    protected void onCancelButtonClick() {
        closeCreateAccountView();
    }

    /**
     * Closes the Create Account view and sends the user back to the previous page.
     */
    @FXML
    protected void onLoginButtonClick() {
        closeCreateAccountView();
    }

    /**
     * Closes the Create Account view and sends the user back to the previous page.
     */
    private void closeCreateAccountView() {
        Stage stage = (Stage) this.aNameTextField.getScene().getWindow();
        stage.close();
    }
}
