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

public class HomeController {
    @FXML
    private Label aInformationLabel;

    @FXML
    private ListView<Movie> aMovieListView;

    @FXML
    private Button aAddButton;

    @FXML
    private Button aDeleteButton;

    private User aUser;

    private MovieList aMovieList;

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

    @FXML
    public void setHome(User pUser) {
        this.aUser = pUser;
        managerView(this.aUser);
        displayMovies();
    }

    private boolean isManager(User pUser) {
        return pUser.getType() == UserType.MANAGER;
    }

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

    private void displayMovies() {
        this.aMovieListView.setItems(this.aMovieList.getMovies());
    }

    @FXML
    protected void openMovieDetailsView(Movie pMovie) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("movie-details.fxml"));
        Parent view = fxmlLoader.load();
        MovieDetailsController controller = fxmlLoader.getController();
        controller.setMovieDetails(pMovie, this.aUser);
        Scene nextScene = new Scene(view, 500, 500);
        Stage nextStage = new Stage();
        nextStage.setScene(nextScene);
        nextStage.setTitle("Movie Details: " + pMovie.getTitle());
        nextStage.initModality(Modality.WINDOW_MODAL);
        nextStage.initOwner(this.aMovieListView.getScene().getWindow());
        nextStage.showAndWait();

        this.aMovieListView.refresh();
    }

    @FXML
    protected void onLogOutButtonClick() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("loginmanager.fxml"));
        Parent view = fxmlLoader.load();
        Scene nextScene = new Scene(view, 500, 500);
        Stage nextStage = (Stage) this.aMovieListView.getScene().getWindow();
        nextStage.setScene(nextScene);
        nextStage.setTitle("Login");
    }

    @FXML
    protected void onAddButtonClick(ActionEvent pEvent) throws IOException {
        if (isManager(aUser)) {
            FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("managemovies.fxml"));
            Parent view = fxmlLoader.load();
            Scene nextScene = new Scene(view, 500, 500);
            Stage nextStage = new Stage();
            nextStage.setScene(nextScene);
            nextStage.setTitle("Manage Movies");
            nextStage.initModality(Modality.WINDOW_MODAL);
            nextStage.initOwner(((Node) pEvent.getSource()).getScene().getWindow());
            nextStage.showAndWait();

            this.aMovieListView.refresh();
        }
    }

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

    @FXML
    protected void onCloseButtonClick() {
        Stage stage = (Stage) this.aMovieListView.getScene().getWindow();
        stage.close();
    }
}
