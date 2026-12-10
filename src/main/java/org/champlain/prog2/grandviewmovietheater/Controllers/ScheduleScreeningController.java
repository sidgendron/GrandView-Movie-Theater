package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DateCell;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListCell;
import javafx.stage.Stage;

import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.Movie;
import org.champlain.prog2.grandviewmovietheater.Model.MovieList;
import org.champlain.prog2.grandviewmovietheater.Model.Screening;
import org.champlain.prog2.grandviewmovietheater.Model.ScreeningDate;
import org.champlain.prog2.grandviewmovietheater.Model.ScreeningDateList;
import org.champlain.prog2.grandviewmovietheater.Model.ScreeningRoom;

import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Controls the Schedule Screening view.
 *
 * <p>Allows the manager to schedule a new screening or modify
 * an existing screening by selecting a movie, date, time, and room.</p>
 *
 * @author Keren
 */
public class ScheduleScreeningController {

    // FXML components
    @FXML
    private ComboBox<Movie> movieComboBox;

    @FXML
    private DatePicker datePicker;

    @FXML
    private ComboBox<LocalTime> timeComboBox;

    @FXML
    private ComboBox<ScreeningRoom> roomComboBox;

    @FXML
    private Button backButton;

    @FXML
    private Button scheduleScreeningButton;

    // Stores the screening currently being modified.
    // It remains null when creating a new screening.
    private Screening aSelectedScreening;

    /**
     * Initializes the scheduling screen.
     *
     * <p>Loads the available movies and screening rooms,
     * configures the ComboBoxes, prevents selecting past dates,
     * and loads the available times for today's date.</p>
     */
    @FXML
    public void initialize() {

        // Load all available movies into the ComboBox.
        movieComboBox.setItems(
                MovieList.getMovieList().getMovies()
        );

        // Display movie titles instead of object references.
        movieComboBox.setCellFactory(listView ->
                new ListCell<>() {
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

        movieComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Movie pMovie, boolean pEmpty) {
                super.updateItem(pMovie, pEmpty);

                if (pEmpty || pMovie == null) {
                    setText(null);
                } else {
                    setText(pMovie.getTitle());
                }
            }
        });

        // Create the five screening rooms.
        // Each room initially has a capacity of 100.
        List<ScreeningRoom> rooms = new ArrayList<>();

        for (int roomNumber = 1; roomNumber <= 5; roomNumber++) {
            rooms.add(new ScreeningRoom(roomNumber, 100));
        }

        roomComboBox.setItems(
                FXCollections.observableArrayList(rooms)
        );

        // Display room information in the ComboBox.
        roomComboBox.setCellFactory(listView ->
                new ListCell<>() {
                    @Override
                    protected void updateItem(ScreeningRoom pRoom, boolean pEmpty) {
                        super.updateItem(pRoom, pEmpty);

                        if (pEmpty || pRoom == null) {
                            setText(null);
                        } else {
                            setText(pRoom.toString());
                        }
                    }
                }
        );

        roomComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(ScreeningRoom pRoom, boolean pEmpty) {
                super.updateItem(pRoom, pEmpty);

                if (pEmpty || pRoom == null) {
                    setText(null);
                } else {
                    setText(pRoom.toString());
                }
            }
        });

        // Display times in a readable format.
        timeComboBox.setCellFactory(listView ->
                new ListCell<>() {
                    @Override
                    protected void updateItem(LocalTime pTime, boolean pEmpty) {
                        super.updateItem(pTime, pEmpty);

                        if (pEmpty || pTime == null) {
                            setText(null);
                        } else {
                            setText(pTime.toString());
                        }
                    }
                }
        );

        timeComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(LocalTime pTime, boolean pEmpty) {
                super.updateItem(pTime, pEmpty);

                if (pEmpty || pTime == null) {
                    setText(null);
                } else {
                    setText(pTime.toString());
                }
            }
        });

        // Prevent the manager from selecting dates in the past.
        datePicker.setDayCellFactory(picker ->
                new DateCell() {
                    @Override
                    public void updateItem(LocalDate pDate, boolean pEmpty) {
                        super.updateItem(pDate, pEmpty);

                        setDisable(
                                pEmpty || pDate.isBefore(LocalDate.now())
                        );
                    }
                }
        );

        // Set today's date as the default date.
        datePicker.setValue(LocalDate.now());

        // Load the available times for the selected date.
        updateAvailableTimes();
    }

    /**
     * Loads the information of an existing screening into the form.
     *
     * <p>Pre-fills the movie, date, time, and room fields when
     * the manager chooses to edit an existing screening.</p>
     *
     * @param pScreening the screening being modified
     */
    public void setScreening(Screening pScreening) {

        this.aSelectedScreening = pScreening;

        if (pScreening != null) {

            movieComboBox.setValue(pScreening.getMovie());

            datePicker.setValue(
                    pScreening.getScreeningDate().getScreeningDate()
            );

            updateAvailableTimes();

            timeComboBox.setValue(
                    pScreening.getStartDateTime().toLocalTime()
            );

            roomComboBox.setValue(
                    pScreening.getScreeningRoom()
            );
        }
    }

    /**
     * Updates the available times when the selected date changes.
     */
    @FXML
    private void handleDateSelection() {
        updateAvailableTimes();
    }

    /**
     * Generates screening times according to the selected day.
     *
     * <p>Weekdays: 3:00 PM to 11:30 PM.</p>
     * <p>Weekends: 10:00 AM to 11:30 PM.</p>
     *
     * <p>Available times are generated at 30-minute intervals.</p>
     */
    private void updateAvailableTimes() {

        // Get the selected date.
        LocalDate selectedDate = datePicker.getValue();

        // Clear previous times before generating new ones.
        timeComboBox.getItems().clear();

        if (selectedDate == null) {
            return;
        }

        // Check whether the selected date is Saturday or Sunday.
        DayOfWeek day = selectedDate.getDayOfWeek();

        boolean isWeekend =
                day == DayOfWeek.SATURDAY
                        || day == DayOfWeek.SUNDAY;

        // Set the opening time according to the selected day.
        LocalTime startTime;

        if (isWeekend) {
            startTime = LocalTime.of(10, 0);
        } else {
            startTime = LocalTime.of(15, 0);
        }

        // Set the closing time.
        LocalTime endTime = LocalTime.of(23, 30);

        // Generate available times every 30 minutes.
        List<LocalTime> availableTimes = new ArrayList<>();

        int startMinutes = startTime.getHour() * 60
                + startTime.getMinute();

        int endMinutes = endTime.getHour() * 60
                + endTime.getMinute();

        for (int minutes = startMinutes;
             minutes <= endMinutes;
             minutes += 30) {

            availableTimes.add(
                    LocalTime.of(minutes / 60, minutes % 60)
            );
        }

        // Display the generated times in the ComboBox.
        timeComboBox.setItems(
                FXCollections.observableArrayList(availableTimes)
        );
    }

    /**
     * Validates the form and creates or updates a screening.
     *
     * <p>Checks that all required fields are completed and that
     * the selected room is available before saving the screening.
     * If editing, the original screening is replaced with the updated one.</p>
     */
    @FXML
    private void handleScheduleScreening() {

        // Get the values selected by the manager.
        Movie selectedMovie = movieComboBox.getValue();
        LocalDate selectedDate = datePicker.getValue();
        LocalTime selectedTime = timeComboBox.getValue();
        ScreeningRoom selectedRoom = roomComboBox.getValue();

        // Make sure all required fields have been completed.
        if (selectedMovie == null
                || selectedDate == null
                || selectedTime == null
                || selectedRoom == null) {

            showError("Please complete all fields before scheduling.");
            return;
        }

        // Find an existing ScreeningDate for the selected date.
        ScreeningDate targetDate = findScreeningDate(selectedDate);

        boolean isNewDate = false;

        // Create a new ScreeningDate if this date does not exist yet.
        if (targetDate == null) {
            targetDate = new ScreeningDate(selectedDate);
            isNewDate = true;
        }

        // Create the screening using the selected information.
        Screening newScreening = new Screening(
                selectedMovie,
                targetDate,
                selectedTime,
                selectedRoom
        );

        // Get every screening currently stored in the application.
        List<Screening> existingScreenings = getAllScreenings();

        // When editing, exclude the original screening from the
        // availability check so it does not conflict with itself.
        if (aSelectedScreening != null) {
            existingScreenings.remove(aSelectedScreening);
        }

        // Check whether the selected room is available.
        if (!selectedRoom.isAvailable(
                newScreening,
                existingScreenings
        )) {
            showError(
                    "This room is already occupied during that time. "
                            + "Please choose another time or room."
            );
            return;
        }

        // If editing, remove the original screening from its old date.
        if (aSelectedScreening != null) {

            ScreeningDate oldDate =
                    aSelectedScreening.getScreeningDate();

            oldDate.removeScreening(aSelectedScreening);

            // Remove the old date from the global list if it is now empty
            // and the screening was moved to a different date.
            if (oldDate.getScreenings().isEmpty()
                    && !oldDate.getScreeningDate().equals(selectedDate)) {

                ScreeningDateList.getScreeningDateList()
                        .removeScreeningDate(oldDate);
            }
        }

        // Register the date globally if it is a new date.
        if (isNewDate) {
            ScreeningDateList.getScreeningDateList()
                    .addScreeningDate(targetDate);
        }

        // Add the new or updated screening to its selected date.
        targetDate.addScreening(newScreening);

        showInformation(
                aSelectedScreening == null
                        ? "Screening scheduled successfully!"
                        : "Screening updated successfully!"
        );

        // Return to the Manage Screenings page.
        openManageScreeningsView();
    }

    /**
     * Finds an existing ScreeningDate using its LocalDate.
     *
     * @param pDate the date to search for
     * @return the matching ScreeningDate, or null if it does not exist
     */
    private ScreeningDate findScreeningDate(LocalDate pDate) {

        for (ScreeningDate screeningDate :
                ScreeningDateList.getScreeningDateList().getScreeningDates()) {

            if (screeningDate.getScreeningDate().equals(pDate)) {
                return screeningDate;
            }
        }

        return null;
    }

    /**
     * Collects all screenings from every registered date.
     *
     * @return a list containing all existing screenings
     */
    private List<Screening> getAllScreenings() {

        List<Screening> allScreenings = new ArrayList<>();

        for (ScreeningDate screeningDate :
                ScreeningDateList.getScreeningDateList().getScreeningDates()) {

            allScreenings.addAll(screeningDate.getScreenings());
        }

        return allScreenings;
    }

    /**
     * Returns to the Manage Screenings page.
     *
     * <p>Opens the previous view in the current application window.</p>
     */
    @FXML
    private void handleBack() {
        openManageScreeningsView();
    }

    /**
     * Opens the Manage Screenings page and restores the selected movie.
     *
     * <p>Loads the Manage Screenings FXML, retrieves its controller,
     * and passes the currently selected movie back to it so the
     * manager can continue managing that movie's screenings.</p>
     */
    private void openManageScreeningsView() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "managescreenings.fxml"
                    )
            );

            Parent view = loader.load();

            ManageScreeningsController controller =
                    loader.getController();

            // Restore the selected movie when returning to the previous page.
            Movie selectedMovie = movieComboBox.getValue();

            if (selectedMovie != null) {
                controller.setMovie(selectedMovie);
            }

            Stage stage = (Stage) backButton.getScene().getWindow();

            stage.setScene(new Scene(view));
            stage.setTitle("GrandView Theatre - Manage Screenings");
            stage.show();

        } catch (IOException | NullPointerException e) {

            e.printStackTrace();

            showError("Unable to return to the Manage Screenings page.");
        }
    }

    /**
     * Displays an error message.
     *
     * @param pMessage the message to display
     */
    private void showError(String pMessage) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("GrandView Theatre");
        alert.setHeaderText("Unable to Complete Action");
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

        alert.setTitle("GrandView Theatre");
        alert.setHeaderText("Success");
        alert.setContentText(pMessage);

        alert.showAndWait();
    }
}
