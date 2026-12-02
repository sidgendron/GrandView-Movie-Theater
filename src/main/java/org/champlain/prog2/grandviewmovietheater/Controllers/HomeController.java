package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.*;

import java.io.IOException;

public class HomeController {
    @FXML
    private Button aLogOutButton;

    @FXML
    private Label aInformationLabel;

    @FXML
    private ListView<Movie> aMovieListView;

    @FXML
    private Button aAddButton;

    @FXML
    private Button aDeleteButton;

    @FXML
    private Button aCloseButton;

    @FXML
    public void initialize() {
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
    public void setHome() {
        displayMovies();
    }

    @FXML
    protected void openMovieDetailsView(Movie pMovie) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("movie-details.fxml"));
        Parent view = fxmlLoader.load();
        MovieDetailsController controller = fxmlLoader.getController();
        controller.setMovieDetails(pMovie);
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
    protected void onAddButtonClick(ActionEvent pEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("managemovies.fxml"));
        Parent view = fxmlLoader.load();
        ManageMoviesController controller = fxmlLoader.getController();
        controller.setManageMovies();
        Scene nextScene = new Scene(view, 500, 500);
        Stage nextStage = new Stage();
        nextStage.setScene(nextScene);
        nextStage.setTitle("Manage Movies");
        nextStage.initModality(Modality.WINDOW_MODAL);
        nextStage.initOwner(((Node) pEvent.getSource()).getScene().getWindow());
        nextStage.showAndWait();

        this.aMovieListView.refresh();
    }

    protected void displayMovies() {
        this.aMovieListView.setItems(this.a?.getMovies());
    }

    @FXML
    protected void onDeleteButtonClick() {
        Movie selected = this.aMovieListView.getSelectionModel().getSelectedItem();

        if (selected != null) {
            this.a?.removeMovie(selected);
        } else {
            Alert selectionError = new Alert(Alert.AlertType.ERROR, "Please choose a movie first.");
            selectionError.showAndWait();
        }
    }

    @FXML
    protected void onCloseButtonClick() {
        Stage stage = (Stage) this.aMovieListView.getScene().getWindow();
        stage.close();
    }
}
