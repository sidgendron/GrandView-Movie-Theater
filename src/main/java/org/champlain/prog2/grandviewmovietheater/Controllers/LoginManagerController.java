package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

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

            messageLabel.setText("Please enter your email and password.");

        } else {

            // Authenticate the user using UserList.
            User user = UserList.getInstance().authenticate(email, password);

            if (user == null) {

                messageLabel.setText("Invalid email or password.");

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

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("managerboard.fxml")
            );

            Parent root = loader.load();

            Stage stage = (Stage) loginButton.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("GrandView Theatre - Manager Dashboard");
            stage.show();

        } catch (IOException | NullPointerException e) {

            messageLabel.setText("Unable to open Manager Dashboard.");
            e.printStackTrace();
        }
    }

    /**
     * Opens the customer home view.
     *
     * @param pUser the authenticated customer
     */
    private void openCustomerHome(User pUser) {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("home.fxml")
            );

            Parent root = loader.load();

            HomeController controller = loader.getController();

            controller.setHome(pUser);

            Stage stage = (Stage) loginButton.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("GrandView Theatre - Home");
            stage.show();

        } catch (IOException | NullPointerException e) {

            messageLabel.setText("Unable to open Customer Home.");
            e.printStackTrace();
        }
    }

    /**
     * Handles the Create an Account button.
     */
    @FXML
    private void handleSignUp() {

        messageLabel.setText("Customer registration is not available yet.");
    }

    /**
     * Closes the application.
     */
    @FXML
    private void handleExit() {

        Platform.exit();
    }
}
