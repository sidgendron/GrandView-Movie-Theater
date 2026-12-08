package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;

import java.io.IOException;

/**
 * Controller for the manager dashboard.
 *
 * Allows the manager to navigate to movie management,
 * screening management, and the logs out to the login page.
 *
 * @author Keren
 */
public class ManagerDashboardController {

    @FXML
    private Button manageMoviesButton;

    @FXML
    private Button scheduleShowtimeButton;

    @FXML
    private Button logoutButton;

    /**
     * Opens the movie management page.
     */
    @FXML
    private void handleManageMovies() {

        openView("home-view.fxml",
                "GrandView Theatre - Manage Movies");
    }

    /**
     * Opens the screening management page.
     */
    @FXML
    private void handleManageScreenings() {

        openView("managescreenings.fxml",
                "GrandView Theatre - Manage Screenings");
    }

    /**
     * Logs out the manager and returns to the login page.
     */
    @FXML
    private void handleLogout() {

        openView("loginmanager.fxml",
                "GrandView Theatre - Login");
    }

    /**
     * Loads another FXML page in the current window.
     *
     * @param pFileName the name of the FXML file
     * @param pTitle the title of the window
     */
    private void openView(String pFileName, String pTitle) {

        try {

            FXMLLoader fxmlLoader = new FXMLLoader(
                    GrandViewApplication.class.getResource(pFileName)
            );

            Parent view = fxmlLoader.load();

            Scene nextScene = new Scene(view);

            Stage nextStage = (Stage) logoutButton.getScene().getWindow();

            nextStage.setScene(nextScene);
            nextStage.setTitle(pTitle);
            nextStage.show();

        } catch (IOException | NullPointerException e) {

            Alert navigationError = new Alert(Alert.AlertType.ERROR);

            navigationError.setHeaderText(
                    "Unable to open the requested page."
            );

            navigationError.setContentText(
                    "Please check that " + pFileName
                            + " exists and try again."
            );

            navigationError.showAndWait();
        }
    }
}
