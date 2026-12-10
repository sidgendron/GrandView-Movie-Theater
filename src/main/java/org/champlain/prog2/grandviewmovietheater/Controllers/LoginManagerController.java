package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.User;
import org.champlain.prog2.grandviewmovietheater.Model.UserList;
import org.champlain.prog2.grandviewmovietheater.Model.UserType;

import java.io.IOException;

/**
 * Controller for the GMV login screen.
 *
 * <p>Authenticates users and directs them to the correct view
 * according to their UserType.</p>
 *
 * @author Keren
 */
public class LoginManagerController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    private Button loginButton;

    @FXML
    private Button signUpButton;

    @FXML
    private Button exitButton;

    /**
     * Handles the login button.
     *
     * <p>Checks the entered email and password, authenticates
     * the user, and opens the appropriate view according to
     * the user's account type.</p>
     */
    @FXML
    private void handleLogin() {

        String email = usernameField.getText().trim();
        String password = passwordField.getText();

        // Check that both fields contain information.
        if (email.isEmpty() || password.isEmpty()) {

            messageLabel.setText(
                    "Please enter your email and password."
            );

        } else {

            // Authenticate the user using UserList.
            User user = UserList.getUserList()
                    .authenticate(email, password);

            if (user == null) {

                messageLabel.setText(
                        "Invalid email or password."
                );

            } else if (user.getType() == UserType.MANAGER) {

                // Open the manager dashboard.
                openManagerDashboard(user);

            } else if (user.getType() == UserType.CUSTOMER) {

                // Pass the authenticated customer to the home view.
                openCustomerHome(user);
            }
        }
    }

    /**
     * Opens the manager dashboard after a successful manager login.
     *
     * <p>Passes the authenticated manager to the
     * ManagerDashboardController and replaces the login screen
     * with the manager dashboard.</p>
     *
     * @param pUser the authenticated manager
     */
    private void openManagerDashboard(User pUser) {

        try {

            FXMLLoader fxmlLoader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "managerboard.fxml"
                    )
            );

            Parent view = fxmlLoader.load();

            // Retrieve the manager dashboard controller.
            ManagerDashboardController controller =
                    fxmlLoader.getController();

            // Pass the authenticated manager to the controller.
            controller.setManager(pUser);

            Scene nextScene = new Scene(view);

            Stage nextStage = (Stage) loginButton.getScene().getWindow();

            // Replace the login screen with the manager dashboard.
            nextStage.setScene(nextScene);
            nextStage.setTitle(
                    "GrandView Theatre - Manager Dashboard"
            );
            nextStage.show();

        } catch (IOException | NullPointerException e) {

            Alert navigationError = new Alert(Alert.AlertType.ERROR);

            navigationError.setHeaderText(
                    "Unable to open Manager Dashboard."
            );

            navigationError.setContentText(
                    "Please check that the manager dashboard page exists."
            );

            navigationError.showAndWait();
        }
    }

    /**
     * Opens the customer home view after a successful customer login.
     *
     * <p>Passes the authenticated customer to the HomeController
     * and replaces the login screen with the customer home view.</p>
     *
     * @param pUser the authenticated customer
     */
    private void openCustomerHome(User pUser) {

        try {

            FXMLLoader fxmlLoader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "home-view.fxml"
                    )
            );

            Parent view = fxmlLoader.load();

            HomeController controller = fxmlLoader.getController();

            // Give the home controller the logged-in customer's information.
            controller.setHome(pUser);

            // Set the Home view dimensions to 650 x 529.
            Scene nextScene = new Scene(view, 650, 529);

            Stage nextStage = (Stage) loginButton.getScene().getWindow();

            // Replace the login screen with the customer home view.
            nextStage.setScene(nextScene);
            nextStage.setTitle("GrandView Theatre - Home");
            nextStage.show();

        } catch (IOException | NullPointerException e) {

            Alert navigationError = new Alert(Alert.AlertType.ERROR);

            navigationError.setHeaderText(
                    "Unable to open Customer Home."
            );

            navigationError.setContentText(
                    "Please check that the customer home page exists."
            );

            navigationError.showAndWait();
        }
    }

    /**
     * Opens the Create Account view in a separate modal window.
     *
     * <p>The login window remains open underneath the registration
     * window. Once the registration window is closed, the user
     * can return to the login screen and sign in.</p>
     *
     * @param event the Create an Account button click event
     */
    @FXML
    private void handleSignUp(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "create-account-view.fxml"
                    )
            );

            Parent view = loader.load();

            // Set the Create Account view dimensions to 650 x 628.
            Scene nextScene = new Scene(view, 650, 628);

            // Create a separate window for the registration page.
            Stage nextStage = new Stage();

            nextStage.setScene(nextScene);
            nextStage.setTitle("GrandView Theatre - Create Account");

            // Make the registration window modal.
            nextStage.initModality(Modality.WINDOW_MODAL);

            // Set the login window as the owner.
            Stage loginStage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            nextStage.initOwner(loginStage);

            // Open registration and wait until the window closes.
            nextStage.showAndWait();

        } catch (IOException | NullPointerException e) {
            showError("Unable to open the Create Account page.");
        }
    }

    /**
     * Displays an error alert with the specified message.
     *
     * @param pMessage the error message to display
     */
    private void showError(String pMessage) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("GrandView Theatre");
        alert.setHeaderText("Navigation Error");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }

    /**
     * Closes the application when the user chooses to exit.
     */
    @FXML
    private void handleExit() {

        // Close the application when the user chooses to exit.
        Platform.exit();
    }
}
