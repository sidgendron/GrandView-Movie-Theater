package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.Movie;
import org.champlain.prog2.grandviewmovietheater.Model.MovieList;
import org.champlain.prog2.grandviewmovietheater.Model.Screening;
import org.champlain.prog2.grandviewmovietheater.Model.ScreeningDate;
import org.champlain.prog2.grandviewmovietheater.Model.ScreeningDateList;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Controls the Manage Screenings view.
 *
 * @author Keren
 */
public class ManageScreeningsController {

    @FXML
    private ComboBox<Movie> movieComboBox;

    @FXML
    private ListView<ScreeningDate> dateListView;

    @FXML
    private ListView<Screening> timeListView;

    @FXML
    private Label movieDetailsLabel;

    @FXML
    private Label dateDetailsLabel;

    @FXML
    private Label timeDetailsLabel;

    @FXML
    private Label roomDetailsLabel;

    @FXML
    private Button modifyScreeningButton;

    @FXML
    private Button deleteScreeningButton;

    @FXML
    private Button backButton;

    @FXML
    private Button addScreeningButton;

    private ScreeningDate aSelectedDate;
    private Screening aSelectedScreening;

    /**
     * Initializes the view and loads the available movies.
     */
    @FXML
    public void initialize() {

        this.movieComboBox.setItems(
                MovieList.getMovieList().getMovies()
        );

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

        this.dateListView.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldDate, newDate) -> {
                    this.aSelectedDate = newDate;
                    displayShowtimes();
                });

        this.timeListView.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldScreening, newScreening) -> {
                    this.aSelectedScreening = newScreening;
                    displayScreeningDetails();
                });

        clearDetails();
    }

    /**
     * Loads the scheduled dates for the selected movie.
     */
    @FXML
    private void handleMovieSelection() {

        Movie selectedMovie = this.movieComboBox.getValue();

        this.dateListView.getItems().clear();
        this.timeListView.getItems().clear();

        this.aSelectedDate = null;
        this.aSelectedScreening = null;

        clearDetails();

        if (selectedMovie == null) {
            return;
        }

        List<ScreeningDate> matchingDates = new ArrayList<>();

        for (ScreeningDate screeningDate
                : ScreeningDateList.getScreeningDates()) {

            for (Screening screening : screeningDate.getScreenings()) {

                if (screening.getMovie().getMovieId()
                        == selectedMovie.getMovieId()) {

                    matchingDates.add(screeningDate);
                    break;
                }
            }
        }

        this.dateListView.setItems(
                FXCollections.observableArrayList(matchingDates)
        );
    }

    /**
     * Displays the showtimes for the selected movie and date.
     */
    private void displayShowtimes() {

        this.timeListView.getItems().clear();
        this.aSelectedScreening = null;

        clearDetails();

        Movie selectedMovie = this.movieComboBox.getValue();

        if (this.aSelectedDate == null || selectedMovie == null) {
            return;
        }

        List<Screening> matchingScreenings = new ArrayList<>();

        for (Screening screening : this.aSelectedDate.getScreenings()) {

            if (screening.getMovie().getMovieId()
                    == selectedMovie.getMovieId()) {

                matchingScreenings.add(screening);
            }
        }

        this.timeListView.setItems(
                FXCollections.observableArrayList(matchingScreenings)
        );

        this.timeListView.setCellFactory(listView ->
                new ListCell<Screening>() {
                    @Override
                    protected void updateItem(
                            Screening pScreening,
                            boolean pEmpty) {

                        super.updateItem(pScreening, pEmpty);

                        if (pEmpty || pScreening == null) {
                            setText(null);
                        } else {
                            setText(
                                    pScreening.getStartDateTime()
                                            .format(DateTimeFormatter.ofPattern("h:mm a"))
                                            + " - Room "
                                            + pScreening.getScreeningRoom()
                                            .getRoomNumber()
                            );
                        }
                    }
                }
        );
    }

    /**
     * Displays the details of the selected screening.
     */
    private void displayScreeningDetails() {

        if (this.aSelectedScreening == null) {
            clearDetails();
            return;
        }

        this.movieDetailsLabel.setText(
                "Movie: " + this.aSelectedScreening.getMovie().getTitle()
        );

        this.dateDetailsLabel.setText(
                "Date: " + this.aSelectedScreening.getScreeningDate()
                        .getScreeningDate()
        );

        this.timeDetailsLabel.setText(
                "Time: " + this.aSelectedScreening.getStartDateTime()
                        .format(DateTimeFormatter.ofPattern("h:mm a"))
        );

        this.roomDetailsLabel.setText(
                "Screening Room: "
                        + this.aSelectedScreening.getScreeningRoom()
                        .getRoomNumber()
        );

        this.modifyScreeningButton.setDisable(false);
        this.deleteScreeningButton.setDisable(false);
    }

    /**
     * Clears the screening details and disables the action buttons.
     */
    private void clearDetails() {

        this.movieDetailsLabel.setText("Movie:");
        this.dateDetailsLabel.setText("Date:");
        this.timeDetailsLabel.setText("Time:");
        this.roomDetailsLabel.setText("Screening Room:");

        this.modifyScreeningButton.setDisable(true);
        this.deleteScreeningButton.setDisable(true);
    }

    /**
     * Opens the Schedule Screening view to edit the selected screening.
     */
    @FXML
    private void handleModifyScreening() {

        if (this.aSelectedScreening == null) {
            showError("Please select a screening to edit.");
            return;
        }

        openScheduleScreeningView(true);
    }

    /**
     * Deletes the selected screening.
     */
    @FXML
    private void handleDeleteScreening() {

        if (this.aSelectedScreening == null
                || this.aSelectedDate == null) {

            showError("Please select a screening to delete.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Delete Screening");
        confirmation.setHeaderText("Delete this screening?");
        confirmation.setContentText(
                "Are you sure you want to delete the selected screening?"
        );

        if (confirmation.showAndWait().orElse(null)
                != javafx.scene.control.ButtonType.OK) {
            return;
        }

        this.aSelectedDate.removeScreening(this.aSelectedScreening);

        if (this.aSelectedDate.getScreenings().isEmpty()) {
            ScreeningDateList.removeScreeningDate(this.aSelectedDate);
        }

        showInformation("Screening deleted successfully.");

        handleMovieSelection();
    }

    /**
     * Opens the Schedule Screening view to add a new screening.
     */
    @FXML
    private void handleAddScreening() {
        openScheduleScreeningView(false);
    }

    /**
     * Opens the Schedule Screening view.
     *
     * @param pEditMode true when editing an existing screening
     */
    private void openScheduleScreeningView(boolean pEditMode) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "schedulescreening.fxml"
                    )
            );

            Parent view = loader.load();

            ScheduleScreeningController controller =
                    loader.getController();

            if (pEditMode) {
                controller.setScreening(this.aSelectedScreening);
            }

            Stage stage = (Stage) addScreeningButton
                    .getScene().getWindow();

            stage.setScene(new Scene(view));
            stage.setTitle("GrandView Theatre - Schedule Screening");
            stage.show();

        } catch (IOException | NullPointerException e) {
            showError(
                    "Unable to open the Schedule Screening view."
            );
        }
    }

    /**
     * Returns to the Manager Dashboard.
     */
    @FXML
    private void handleBack() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "managerboard.fxml"
                    )
            );

            Parent view = loader.load();

            Stage stage = (Stage) backButton.getScene().getWindow();

            stage.setScene(new Scene(view));
            stage.setTitle("GrandView Theatre - Manager Dashboard");
            stage.show();

        } catch (IOException | NullPointerException e) {
            showError(
                    "Unable to return to the Manager Dashboard."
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
        alert.setHeaderText("Manage Screenings");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }

    /**
     * Displays an information message.
     *
     * @param pMessage the message to display
     */
    private void showInformation(String pMessage) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText("Manage Screenings");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }
}

