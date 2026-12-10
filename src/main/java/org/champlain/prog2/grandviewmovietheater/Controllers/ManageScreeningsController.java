package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.Movie;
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
 * <p>Displays the scheduled dates and showtimes for the movie
 * selected by the manager on the previous page. The manager
 * can also modify or delete existing screenings.</p>
 *
 * @author Keren
 */
public class ManageScreeningsController {

    @FXML
    private Label movieNameLabel;

    @FXML
    private ListView<ScreeningDate> dateListView;

    @FXML
    private ListView<Screening> timeListView;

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

    private Movie aSelectedMovie;
    private ScreeningDate aSelectedDate;
    private Screening aSelectedScreening;

    /**
     * Initializes the Manage Screenings view.
     *
     * <p>Configures the date and screening lists and adds selection
     * listeners to display showtimes and screening details when
     * the manager selects an item.</p>
     */
    @FXML
    public void initialize() {

        // Display dates in a readable format.
        this.dateListView.setCellFactory(listView ->
                new ListCell<ScreeningDate>() {
                    @Override
                    protected void updateItem(
                            ScreeningDate pDate,
                            boolean pEmpty) {

                        super.updateItem(pDate, pEmpty);

                        if (pEmpty || pDate == null) {
                            setText(null);
                        } else {
                            setText(String.valueOf(pDate.getScreeningDate()));
                        }
                    }
                }
        );

        // Display showtimes when the manager selects a date.
        this.dateListView.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldDate, newDate) -> {
                    this.aSelectedDate = newDate;
                    displayShowtimes();
                });

        // Display screening details when the manager selects a showtime.
        this.timeListView.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldScreening, newScreening) -> {
                    this.aSelectedScreening = newScreening;
                    displayScreeningDetails();
                });

        clearDetails();
    }

    /**
     * Receives the movie selected on the previous page.
     *
     * <p>Stores the selected movie, displays its title, and loads
     * the dates on which it has scheduled screenings.</p>
     *
     * @param pMovie the movie selected by the manager
     */
    public void setMovie(Movie pMovie) {

        this.aSelectedMovie = pMovie;

        if (pMovie == null) {
            this.movieNameLabel.setText("Movie Name");
            this.dateListView.getItems().clear();
            this.timeListView.getItems().clear();
            clearDetails();
            return;
        }

        // Display the selected movie's title.
        this.movieNameLabel.setText(pMovie.getTitle());

        loadScreeningDates();
    }

    /**
     * Loads all dates that contain screenings for the selected movie.
     *
     * <p>Searches the shared screening date collection and displays
     * only the dates that contain at least one screening of the
     * currently selected movie.</p>
     */
    private void loadScreeningDates() {

        this.dateListView.getItems().clear();
        this.timeListView.getItems().clear();

        this.aSelectedDate = null;
        this.aSelectedScreening = null;

        clearDetails();

        if (this.aSelectedMovie == null) {
            return;
        }

        List<ScreeningDate> matchingDates = new ArrayList<>();

        // Find every date that has a screening for this movie.
        for (ScreeningDate screeningDate
                : ScreeningDateList.getScreeningDateList().getScreeningDates()) {

            for (Screening screening : screeningDate.getScreenings()) {

                if (screening.getMovie().getMovieId()
                        == this.aSelectedMovie.getMovieId()) {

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
     *
     * <p>Filters the screenings for the selected date and displays
     * only those belonging to the currently selected movie.</p>
     */
    private void displayShowtimes() {

        this.timeListView.getItems().clear();
        this.aSelectedScreening = null;

        clearDetails();

        if (this.aSelectedDate == null || this.aSelectedMovie == null) {
            return;
        }

        List<Screening> matchingScreenings = new ArrayList<>();

        // Find the selected movie's showtimes on this date.
        for (Screening screening : this.aSelectedDate.getScreenings()) {

            if (screening.getMovie().getMovieId()
                    == this.aSelectedMovie.getMovieId()) {

                matchingScreenings.add(screening);
            }
        }

        this.timeListView.setItems(
                FXCollections.observableArrayList(matchingScreenings)
        );

        // Show the time and room number in the list.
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
     *
     * <p>Updates the room information and enables the modify
     * and delete buttons when a screening is selected.</p>
     */
    private void displayScreeningDetails() {

        if (this.aSelectedScreening == null) {
            clearDetails();
            return;
        }

        // Display the selected screening room.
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
     *
     * <p>Resets the room information and prevents the manager from
     * modifying or deleting a screening until one is selected.</p>
     */
    private void clearDetails() {

        this.roomDetailsLabel.setText("Screening Room:");

        this.modifyScreeningButton.setDisable(true);
        this.deleteScreeningButton.setDisable(true);
    }

    /**
     * Opens the Schedule Screening view to edit the selected screening.
     *
     * <p>Checks that a screening has been selected before opening
     * the scheduling form in edit mode.</p>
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
     * Deletes the selected screening after manager confirmation.
     *
     * <p>Removes the screening from its date, removes the date itself
     * if it no longer contains any screenings, and refreshes the lists.</p>
     */
    @FXML
    private void handleDeleteScreening() {

        if (this.aSelectedScreening == null
                || this.aSelectedDate == null) {

            showError("Please select a screening to delete.");
            return;
        }

        // Ask the manager to confirm before deleting the screening.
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

        // Remove the date if it no longer contains any screenings.
        if (this.aSelectedDate.getScreenings().isEmpty()) {
            ScreeningDateList.getScreeningDateList()
                    .removeScreeningDate(this.aSelectedDate);
        }

        showInformation("Screening deleted successfully.");

        // Refresh the dates and showtimes after deletion.
        loadScreeningDates();
    }

    /**
     * Opens the Schedule Screening view to add a new screening.
     *
     * <p>Opens the scheduling form in add mode without pre-filling
     * an existing screening.</p>
     */
    @FXML
    private void handleAddScreening() {
        openScheduleScreeningView(false);
    }

    /**
     * Opens the Schedule Screening view.
     *
     * <p>Loads the scheduling form and passes the selected screening
     * to its controller when editing an existing screening. The form
     * is opened in the current application window.</p>
     *
     * @param pEditMode true when editing an existing screening;
     *                  false when adding a new screening
     */
    private void openScheduleScreeningView(boolean pEditMode) {

        try {
            System.out.println("1. Add/Edit button clicked.");

            // Locate the Schedule Screening FXML.
            java.net.URL fxmlLocation =
                    GrandViewApplication.class.getResource(
                            "scheduleshowtime.fxml"
                    );

            System.out.println("2. FXML location: " + fxmlLocation);

            if (fxmlLocation == null) {
                throw new IOException(
                        "Cannot find scheduleshowtime.fxml. Check its location and filename."
                );
            }

            // Load the FXML.
            FXMLLoader loader = new FXMLLoader(fxmlLocation);

            Parent view = loader.load();

            System.out.println("3. Schedule Screening FXML loaded successfully.");

            // Get the Schedule Screening controller.
            ScheduleScreeningController controller = loader.getController();

            // Only pre-fill the form when editing.
            if (pEditMode) {
                controller.setScreening(aSelectedScreening);
            }

            System.out.println("4. Controller initialized successfully.");

            // Get the current application window.
            Stage stage = (Stage) addScreeningButton.getScene().getWindow();

            // Display the Schedule Screening page.
            stage.setScene(new Scene(view));
            stage.setTitle("GrandView Theatre - Schedule Screening");
            stage.show();

            System.out.println("5. Schedule Screening page displayed.");

        } catch (Exception e) {

            System.out.println("ERROR WHILE OPENING SCHEDULE SCREENING:");

            e.printStackTrace();

            showError(
                    "Unable to open Schedule Screening: "
                            + e.getMessage()
            );
        }
    }

    /**
     * Returns to the Manager Dashboard.
     *
     * <p>Loads the Manager Dashboard view and displays it in
     * the current application window.</p>
     *
     * @throws IOException if the Manager Dashboard FXML file cannot be loaded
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

            // Return to the manager dashboard in the same window.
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
     * @param pMessage the error message to display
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
     * @param pMessage the information message to display
     */
    private void showInformation(String pMessage) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText("Manage Screenings");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }
}