package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListCell;
import javafx.stage.Stage;

import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.Movie;
import org.champlain.prog2.grandviewmovietheater.Model.MovieList;
import org.champlain.prog2.grandviewmovietheater.Model.User;

import java.io.IOException;

/**
 * Controller for the manager dashboard.
 *
 * <p>Allows the manager to navigate to movie management,
 * select a movie for screening management, and log out.</p>
 *
 * @author Keren
 */
public class ManagerDashboardController {

    @FXML
    private Button manageMoviesButton;

    @FXML
    private ComboBox<Movie> movieComboBox;

    @FXML
    private Button scheduleShowtimeButton;

    @FXML
    private Button logoutButton;

    // Stores the currently logged-in manager.
    private User aManager;

    /**
     * Receives the authenticated manager from the login controller.
     *
     * @param pUser the authenticated manager
     */
    public void setManager(User pUser) {
        this.aManager = pUser;
    }

    /**
     * Initializes the dashboard and loads the available movies.
     */
    @FXML
    public void initialize() {

        // Load all available movies into the ComboBox.
        this.movieComboBox.setItems(
                MovieList.getMovieList().getMovies()
        );

        // Display movie titles instead of object references.
        this.movieComboBox.setCellFactory(listView ->
                new ListCell<Movie>() {
                    @Override
                    protected void updateItem(Movie pMovie, boolean pEmpty) {
                        super.updateItem(pMovie, pEmpty);

                        if (pEmpty || pMovie == null) {
                            setText(null);
                        } else {
                            setText(pMovie.getTitle());
                        }
                    }
                }
        );

        this.movieComboBox.setButtonCell(
                new ListCell<Movie>() {
                    @Override
                    protected void updateItem(Movie pMovie, boolean pEmpty) {
                        super.updateItem(pMovie, pEmpty);

                        if (pEmpty || pMovie == null) {
                            setText(null);
                        } else {
                            setText(pMovie.getTitle());
                        }
                    }
                }
        );
    }

    /**
     * Opens the movie management page.
     */
    @FXML
    private void handleManageMovies() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "home-view.fxml"
                    )
            );

            Parent view = loader.load();

            HomeController controller = loader.getController();

            // Pass the manager to HomeController.
            controller.setHome(this.aManager);

            Stage stage = (Stage) manageMoviesButton
                    .getScene().getWindow();

            // Set the Home view dimensions to 650 x 529.
            stage.setScene(new Scene(view, 650, 529));
            stage.setTitle("GrandView Theatre - Manage Movies");
            stage.show();

        } catch (IOException | NullPointerException e) {

            showError("Unable to open the Manage Movies view.");
        }
    }

    /**
     * Opens the screening management page for the selected movie.
     */
    @FXML
    private void handleManageScreenings() {

        Movie selectedMovie = this.movieComboBox.getValue();

        // Make sure a movie has been selected first.
        if (selectedMovie == null) {
            showError("Please select a movie before managing screenings.");
            return;
        }

        try {

            FXMLLoader loader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "managescreenings.fxml"
                    )
            );

            Parent view = loader.load();

            ManageScreeningsController controller =
                    loader.getController();

            // Pass the selected movie to the Manage Screenings view.
            controller.setMovie(selectedMovie);

            Stage stage = (Stage) scheduleShowtimeButton
                    .getScene().getWindow();

            // Display the selected movie's screenings.
            stage.setScene(new Scene(view));
            stage.setTitle("GrandView Theatre - Manage Screenings");
            stage.show();

        } catch (IOException | NullPointerException e) {
            showError("Unable to open the Manage Screenings view.");
        }
    }

    /**
     * Logs out the manager and returns to the login page.
     */
    @FXML
    private void handleLogout() {

        // Return to the login screen.
        openView(
                "loginmanager.fxml",
                "GrandView Theatre - Login"
        );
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

            // Display the requested page in the same application window.
            nextStage.setScene(nextScene);
            nextStage.setTitle(pTitle);
            nextStage.show();

        } catch (IOException | NullPointerException e) {

            showError(
                    "Unable to open the requested page. Please check that "
                            + pFileName + " exists and try again."
            );
        }
    }

    /**
     * Displays an error message.
     *
     * @param pMessage the message to display
     */
    private void showError(String pMessage) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Manager Dashboard");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }
}
