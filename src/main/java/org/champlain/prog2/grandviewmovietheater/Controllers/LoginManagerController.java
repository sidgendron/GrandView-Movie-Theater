package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.User;
import org.champlain.prog2.grandviewmovietheater.Model.UserList;
import org.champlain.prog2.grandviewmovietheater.Model.UserType;

import java.io.IOException;

/**
 * Controller for the GMV login screen.
 *
 * Authenticates users and directs them to the correct view
 * according to their UserType.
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
     * Authenticates the user and opens the appropriate view.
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

                openManagerDashboard();

            } else if (user.getType() == UserType.CUSTOMER) {

                openCustomerHome(user);
            }
        }
    }

    /**
     * Opens the manager dashboard.
     */
    private void openManagerDashboard() {

        try {

            FXMLLoader fxmlLoader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "managerboard.fxml"
                    )
            );

            Parent view = fxmlLoader.load();

            Scene nextScene = new Scene(view);

            Stage nextStage = (Stage) loginButton.getScene().getWindow();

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
     * Opens the customer home view.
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

            controller.setHome(pUser);

            Scene nextScene = new Scene(view);

            Stage nextStage = (Stage) loginButton.getScene().getWindow();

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
     * Handles the Create an Account button.
     */
    @FXML
    private void handleSignUp() {

        messageLabel.setText(
                "Customer registration is not available yet."
        );
    }

    /**
     * Closes the application.
     */
    @FXML
    private void handleExit() {

        Platform.exit();
    }
}
