package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.*;

import java.io.IOException;
import java.util.Optional;

/**
 * Represents the controller responsible for displaying the list of available/upcoming movies
 * at the movie theater.
 *
 * @author Sydney Gendron
 */
public class HomeController {
    /**
     * Holds the Label for instructions/information.
     */
    @FXML
    private Label aInformationLabel;

    /**
     * Holds the ListView for displaying the available/upcoming movies.
     */
    @FXML
    private ListView<Movie> aMovieListView;

    /**
     * Holds the button used by managers to add movies.
     */
    @FXML
    private Button aAddButton;

    /**
     * Holds the button used by managers to delete movies.
     */
    @FXML
    private Button aDeleteButton;

    /**
     * Holds the user logged in.
     */
    private User aUser;

    /**
     * Holds the singleton movie list.
     */
    private MovieList aMovieList;

    /**
     * Initializes the controller.
     * It retrieves the list of movies and sets up the items to open the Movie Details page
     * when they are double-clicked.
     */
    @FXML
    public void initialize() {
        this.aMovieList = MovieList.getMovieList();

        this.aMovieListView.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Movie selected = this.aMovieListView.getSelectionModel().getSelectedItem();

                if (selected != null) {
                    try {
                        openMovieDetailsView(selected);
                    } catch (IOException e) {
                        Alert selectionError = new Alert(Alert.AlertType.ERROR);
                        selectionError.setHeaderText("Unable to open the movie details view.");
                        selectionError.setContentText("Make sure a movie is selected and try again.");
                        selectionError.showAndWait();
                    }
                }
            }
        });
    }

    /**
     * Initializes the Home view with the user logged in.
     * It sets up the page according to the user currently logged in.
     *
     * @param pUser User object for the user logged in.
     */
    @FXML
    public void setHome(User pUser) {
        this.aUser = pUser;
        managerView(this.aUser);
        displayMovies();
    }

    /**
     * Checks if the user logged in is a manager.
     *
     * @param pUser User object to check the user logged in.
     * @return True if the user is a manager, false otherwise.
     */
    private boolean isManager(User pUser) {
        return pUser.getType() == UserType.MANAGER;
    }

    /**
     * Sets up the page according to the user logged in.
     * Allows the manager to add and delete movies, and hides these buttons from customers.
     *
     * @param pUser User object for the user logged in.
     */
    private void managerView(User pUser) {
        if (isManager(pUser)) {
            this.aInformationLabel.setText("Double click on a movie to view and edit its details.");
            this.aAddButton.setVisible(true);
            this.aAddButton.setManaged(true);
            this.aDeleteButton.setVisible(true);
            this.aDeleteButton.setManaged(true);
        } else {
            this.aInformationLabel.setText("Our list of currently available movies!");
            this.aAddButton.setVisible(false);
            this.aAddButton.setManaged(false);
            this.aDeleteButton.setVisible(false);
            this.aDeleteButton.setManaged(false);
        }
    }

    /**
     * Displays the movies stored in the movie list.
     */
    private void displayMovies() {
        this.aMovieListView.setItems(this.aMovieList.getMovies());
    }

    /**
     * Opens the Movie Details view for the specified movie.
     * It passes the selected movie and the user logged in to the controller.
     *
     * @param pMovie Movie object for the movie that was selected.
     * @throws IOException If the Movie Details FXML file cannot be loaded.
     */
    @FXML
    protected void openMovieDetailsView(Movie pMovie) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("movie-details-view.fxml"));
        Parent view = fxmlLoader.load();
        MovieDetailsController controller = fxmlLoader.getController();
        controller.setMovieDetails(pMovie, this.aUser);
        Scene nextScene = new Scene(view, 650, 678);
        Stage nextStage = new Stage();
        nextStage.setScene(nextScene);
        nextStage.setTitle("Movie Details: " + pMovie.getTitle());
        nextStage.initModality(Modality.WINDOW_MODAL);
        nextStage.initOwner(this.aMovieListView.getScene().getWindow());
        nextStage.showAndWait();

        this.aMovieListView.refresh();
    }

    /**
     * Opens the Login page.
     *
     * @throws IOException If the Login FXML file cannot be loaded.
     */
    @FXML
    protected void onLogOutButtonClick() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("loginmanager.fxml"));
        Parent view = fxmlLoader.load();
        Scene nextScene = new Scene(view, 650, 600);
        Stage nextStage = (Stage) this.aMovieListView.getScene().getWindow();
        nextStage.setScene(nextScene);
        nextStage.setTitle("Login");
    }

    /**
     * Opens the Movie Management page for managers to add a new movie.
     *
     * @param pEvent ActionEvent triggered by clicking the add button.
     * @throws IOException If the Movie Management FXML file cannot be loaded.
     */
    @FXML
    protected void onAddButtonClick(ActionEvent pEvent) throws IOException {
        if (isManager(aUser)) {
            FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("managemovies.fxml"));
            Parent view = fxmlLoader.load();
            Scene nextScene = new Scene(view, 650, 600);
            Stage nextStage = new Stage();
            nextStage.setScene(nextScene);
            nextStage.setTitle("Manage Movies");
            nextStage.initModality(Modality.WINDOW_MODAL);
            nextStage.initOwner(((Node) pEvent.getSource()).getScene().getWindow());
            nextStage.showAndWait();

            this.aMovieListView.refresh();
        }
    }

    /**
     * Deletes the selected movie from the list.
     */
    @FXML
    protected void onDeleteButtonClick() {
        if (isManager(aUser)) {
            Movie selected = this.aMovieListView.getSelectionModel().getSelectedItem();

            if (selected != null) {
                Alert deletionConfirmation = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to delete the movie " + selected.getTitle() + "?");
                Optional<ButtonType> result = deletionConfirmation.showAndWait();

                if (result.isPresent() && result.get() == ButtonType.OK) {
                    this.aMovieList.removeMovie(selected);

                    Alert successfulDeleteAlert = new Alert(Alert.AlertType.INFORMATION, "The movie was successfully deleted!");
                    successfulDeleteAlert.show();

                    PauseTransition delay = new PauseTransition(Duration.seconds(5));
                    delay.setOnFinished(event -> successfulDeleteAlert.close());
                    delay.play();
                }
            } else {
                Alert selectionError = new Alert(Alert.AlertType.ERROR, "Please choose a movie first.");
                selectionError.showAndWait();
            }
        }
    }

    /**
     * Closes the Home view and sends the user back to the previous page.
     */
    @FXML
    protected void onCloseButtonClick() {
        Stage stage = (Stage) this.aMovieListView.getScene().getWindow();
        stage.close();
    }
}
