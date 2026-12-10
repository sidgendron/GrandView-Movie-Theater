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
 * <p>This controller allows the manager to enter movie details,
 * choose a poster, and add a new movie to the collection.</p>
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
     * Opens a file chooser to allow the manager to select
     * an image to use as the movie poster.
     *
     * <p>The selected image is stored and displayed as a preview.</p>
     */
    @FXML
    private void handleChooseImage() {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Movie Poster");

        // Only allow common image formats for movie posters.
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Image Files", "*.png", "*.jpg", "*.jpeg"
                )
        );

        Stage stage = (Stage) chooseImageButton.getScene().getWindow();

        // Remember the selected image so it can be saved with the movie.
        this.selectedImageFile = fileChooser.showOpenDialog(stage);

        if (this.selectedImageFile != null) {
            Image image = new Image(
                    this.selectedImageFile.toURI().toString()
            );

            // Show a preview of the selected poster.
            this.movieImageView.setImage(image);
        }
    }

    /**
     * Adds a new movie and its details to the shared movie collection.
     *
     * <p>Checks that all required fields are completed, converts the
     * movie ID and length into integers, and creates a Movie object.
     * After successfully adding the movie, a confirmation message
     * is displayed and the manager is returned to the dashboard.</p>
     */
    @FXML
    private void handleAddMovie() {

        String title = titleField.getText().trim();
        String genre = genreField.getText().trim();
        String language = languageField.getText().trim();
        String description = descriptionArea.getText().trim();

        // Make sure the manager has completed every required field.
        if (movieIdField.getText().isBlank()
                || title.isEmpty()
                || genre.isEmpty()
                || language.isEmpty()
                || lengthField.getText().isBlank()
                || description.isEmpty()
                || selectedImageFile == null) {

            // In case a field is left out.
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

            // Create the movie using the information entered in the form.
            Movie movie = new Movie(
                    movieId,
                    title,
                    genre,
                    language,
                    length,
                    description,
                    selectedImageFile.getAbsolutePath()
            );

            // Add the new movie to the shared movie collection.
            MovieList.getMovieList().addMovie(movie);

            // Show the success message.
            showInformation("Movie added successfully.");

            // Return to the manager dashboard after clicking OK.
            handleBack();

        } catch (NumberFormatException e) {
            showError(
                    "Movie ID and length must be valid numbers."
            );
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
        }
    }

    /**
     * Opens the manager dashboard and replaces the current Add Movie view.
     *
     * <p>The current stage is reused to display the manager dashboard.</p>
     *
     * @throws IOException if the manager dashboard FXML cannot be loaded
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
     * Clears all fields in the Add Movie form.
     *
     * <p>Also removes the selected poster preview and resets
     * the selected image file.</p>
     */
    private void clearFields() {

        // Reset the text fields and description.
        movieIdField.clear();
        titleField.clear();
        genreField.clear();
        languageField.clear();
        lengthField.clear();
        descriptionArea.clear();

        // Remove the poster preview and selected file.
        movieImageView.setImage(null);
        selectedImageFile = null;
    }

    /**
     * Displays an error alert with the specified message.
     *
     * @param pMessage the error message to display
     */
    private void showError(String pMessage) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText("Unable to add movie.");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }

    /**
     * Displays an information alert when a movie is added successfully.
     *
     * @param pMessage the information message to display
     */
    private void showInformation(String pMessage) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText("Movie Added Successfully");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }
}
