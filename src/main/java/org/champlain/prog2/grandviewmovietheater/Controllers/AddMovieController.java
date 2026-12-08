package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.Movie;
import org.champlain.prog2.grandviewmovietheater.Model.MovieList;

import java.io.File;
import java.io.IOException;

/**
 * Controls the Add Movie view.
 *
 * @author Keren
 */
public class AddMovieController {

    @FXML
    private TextField movieIdField;

    @FXML
    private TextField titleField;

    @FXML
    private TextField genreField;

    @FXML
    private TextField languageField;

    @FXML
    private TextField lengthField;

    @FXML
    private TextArea descriptionArea;

    @FXML
    private ImageView movieImageView;

    @FXML
    private Button chooseImageButton;

    @FXML
    private Button backButton;

    @FXML
    private Button addMovieButton;

    private File selectedImageFile;

    /**
     * Opens a file chooser to select a movie poster.
     */
    @FXML
    private void handleChooseImage() {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Movie Poster");

        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Image Files", "*.png", "*.jpg", "*.jpeg"
                )
        );

        Stage stage = (Stage) chooseImageButton.getScene().getWindow();

        this.selectedImageFile = fileChooser.showOpenDialog(stage);

        if (this.selectedImageFile != null) {
            Image image = new Image(
                    this.selectedImageFile.toURI().toString()
            );

            this.movieImageView.setImage(image);
        }
    }

    /**
     * Adds a new movie to the movie collection.
     */
    @FXML
    private void handleAddMovie() {

        String title = titleField.getText().trim();
        String genre = genreField.getText().trim();
        String language = languageField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (movieIdField.getText().isBlank()
                || title.isEmpty()
                || genre.isEmpty()
                || language.isEmpty()
                || lengthField.getText().isBlank()
                || description.isEmpty()
                || selectedImageFile == null) {

            showError(
                    "Please complete all fields and choose a movie poster."
            );
            return;
        }

        try {
            int movieId = Integer.parseInt(
                    movieIdField.getText().trim()
            );

            int length = Integer.parseInt(
                    lengthField.getText().trim()
            );

            Movie movie = new Movie(
                    movieId,
                    title,
                    genre,
                    language,
                    length,
                    description,
                    selectedImageFile.getAbsolutePath()
            );

            MovieList.getMovieList().addMovie(movie);

            showInformation("Movie added successfully.");

            clearFields();

        } catch (NumberFormatException e) {
            showError(
                    "Movie ID and length must be valid numbers."
            );
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    /**
     * Returns to the manager dashboard.
     */
    @FXML
    private void handleBack() {

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "managerboard.fxml"
                    )
            );

            Parent view = fxmlLoader.load();

            Stage nextStage = (Stage) backButton.getScene().getWindow();

            nextStage.setScene(new Scene(view));
            nextStage.setTitle(
                    "GrandView Theatre - Manager Dashboard"
            );
            nextStage.show();

        } catch (IOException | NullPointerException e) {
            showError(
                    "Unable to return to the manager dashboard."
            );
        }
    }

    /**
     * Clears all fields in the form.
     */
    private void clearFields() {

        movieIdField.clear();
        titleField.clear();
        genreField.clear();
        languageField.clear();
        lengthField.clear();
        descriptionArea.clear();

        movieImageView.setImage(null);
        selectedImageFile = null;
    }

    /**
     * Displays an error message.
     *
     * @param pMessage the error message
     */
    private void showError(String pMessage) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Unable to add movie.");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }

    /**
     * Displays the movie added succesfully message
     *
     * @param pMessage the information message
     */
    private void showInformation(String pMessage) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText("Movie Added Successfully");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }
}
