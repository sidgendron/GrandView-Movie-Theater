package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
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
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Controls the Schedule Screening view.
 *
 * @author Keren
 */
public class ScheduleScreeningController {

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

    private Screening aSelectedScreening;

    /**
     * Initializes the view and loads the movies and screening rooms.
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

        // Load the five screening rooms.
        // The initial capacity is a temporary default.
        List<ScreeningRoom> rooms = new ArrayList<>();

        for (int roomNumber = 1; roomNumber <= 5; roomNumber++) {
            rooms.add(new ScreeningRoom(roomNumber, 100));
        }

        this.roomComboBox.setItems(
                FXCollections.observableArrayList(rooms)
        );

        this.roomComboBox.setCellFactory(listView ->
                new ListCell<ScreeningRoom>() {
                    @Override
                    protected void updateItem(
                            ScreeningRoom pRoom,
                            boolean pEmpty) {

                        super.updateItem(pRoom, pEmpty);

                        if (pEmpty || pRoom == null) {
                            setText(null);
                        } else {
                            setText("Room " + pRoom.getRoomNumber()
                                    + " (" + pRoom.getCapacity()
                                    + " seats)");
                        }
                    }
                }
        );

        this.roomComboBox.setButtonCell(
                new ListCell<ScreeningRoom>() {
                    @Override
                    protected void updateItem(
                            ScreeningRoom pRoom,
                            boolean pEmpty) {

                        super.updateItem(pRoom, pEmpty);

                        if (pEmpty || pRoom == null) {
                            setText(null);
                        } else {
                            setText("Room " + pRoom.getRoomNumber()
                                    + " (" + pRoom.getCapacity()
                                    + " seats)");
                        }
                    }
                }
        );

        this.timeComboBox.setCellFactory(listView ->
                new ListCell<LocalTime>() {
                    @Override
                    protected void updateItem(
                            LocalTime pTime,
                            boolean pEmpty) {

                        super.updateItem(pTime, pEmpty);

                        if (pEmpty || pTime == null) {
                            setText(null);
                        } else {
                            setText(pTime.toString());
                        }
                    }
                }
        );

        this.timeComboBox.setButtonCell(
                new ListCell<LocalTime>() {
                    @Override
                    protected void updateItem(
                            LocalTime pTime,
                            boolean pEmpty) {

                        super.updateItem(pTime, pEmpty);

                        if (pEmpty || pTime == null) {
                            setText(null);
                        } else {
                            setText(pTime.toString());
                        }
                    }
                }
        );

        this.datePicker.setDayCellFactory(picker ->
                new javafx.scene.control.DateCell() {
                    @Override
                    public void updateItem(LocalDate pDate, boolean pEmpty) {
                        super.updateItem(pDate, pEmpty);

                        if (pEmpty || pDate.isBefore(LocalDate.now())) {
                            setDisable(true);
                        }
                    }
                }
        );

        this.datePicker.setValue(LocalDate.now());
        updateAvailableTimes();
    }

    /**
     * Loads an existing screening into the form for editing.
     *
     * @param pScreening the screening to edit
     */
    public void setScreening(Screening pScreening) {

        if (pScreening == null) {
            return;
        }

        this.aSelectedScreening = pScreening;

        this.movieComboBox.setValue(pScreening.getMovie());

        this.datePicker.setValue(
                pScreening.getScreeningDate().getScreeningDate()
        );

        updateAvailableTimes();

        this.timeComboBox.setValue(
                pScreening.getStartDateTime().toLocalTime()
        );

        this.roomComboBox.getItems().stream()
                .filter(room -> room.getRoomNumber()
                        == pScreening.getScreeningRoom().getRoomNumber())
                .findFirst()
                .ifPresent(room -> this.roomComboBox.setValue(room));

        this.scheduleScreeningButton.setText("Save Changes");
    }

    /**
     * Updates the available showtimes when the date changes.
     */
    @FXML
    private void handleDateSelection() {
        updateAvailableTimes();
    }

    /**
     * Loads possible showtimes according to the selected date.
     */
    private void updateAvailableTimes() {

        this.timeComboBox.getItems().clear();

        LocalDate selectedDate = this.datePicker.getValue();

        if (selectedDate == null) {
            return;
        }

        LocalTime startTime;
        LocalTime endTime;

        boolean weekend = selectedDate.getDayOfWeek().getValue() >= 6;

        if (weekend) {
            startTime = LocalTime.of(10, 0);
            endTime = LocalTime.of(23, 30);
        } else {
            startTime = LocalTime.of(15, 0);
            endTime = LocalTime.of(23, 30);
        }

        List<LocalTime> availableTimes = new ArrayList<>();

        LocalTime currentTime = startTime;

        while (!currentTime.isAfter(endTime)) {
            availableTimes.add(currentTime);
            currentTime = currentTime.plusMinutes(30);
        }

        this.timeComboBox.setItems(
                FXCollections.observableArrayList(availableTimes)
        );
    }

    /**
     * Schedules a new screening or updates an existing screening.
     */
    @FXML
    private void handleScheduleScreening() {

        Movie selectedMovie = this.movieComboBox.getValue();
        LocalDate selectedDate = this.datePicker.getValue();
        LocalTime selectedTime = this.timeComboBox.getValue();
        ScreeningRoom selectedRoom = this.roomComboBox.getValue();

        if (selectedMovie == null
                || selectedDate == null
                || selectedTime == null
                || selectedRoom == null) {

            showError("Please complete all fields before continuing.");
            return;
        }

        ScreeningDate targetDate = findScreeningDate(selectedDate);

        boolean newDate = false;

        if (targetDate == null) {
            try {
                targetDate = new ScreeningDate(selectedDate);
                newDate = true;
            } catch (IllegalArgumentException e) {
                showError(e.getMessage());
                return;
            }
        }

        Screening newScreening;

        try {
            newScreening = new Screening(
                    selectedMovie,
                    targetDate,
                    selectedTime,
                    selectedRoom
            );
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
            return;
        }

        List<Screening> existingScreenings = getAllScreenings();

        if (this.aSelectedScreening != null) {
            existingScreenings.remove(this.aSelectedScreening);
        }

        if (!selectedRoom.isAvailable(
                newScreening,
                existingScreenings)) {

            showError(
                    "This screening room is already booked during that time."
            );
            return;
        }

        // Remove the old screening when editing.
        if (this.aSelectedScreening != null) {

            ScreeningDate oldDate =
                    this.aSelectedScreening.getScreeningDate();

            oldDate.removeScreening(this.aSelectedScreening);

            // Keep the date if the replacement screening uses that same date.
            if (oldDate.getScreenings().isEmpty()
                    && !oldDate.getScreeningDate().equals(selectedDate)) {

                ScreeningDateList.getScreeningDateList()
                        .removeScreeningDate(oldDate);
            }
        }

        try {

            if (newDate) {
                ScreeningDateList.getScreeningDateList()
                        .addScreeningDate(targetDate);
            }

            targetDate.addScreening(newScreening);

            showInformation(
                    this.aSelectedScreening == null
                            ? "Screening scheduled successfully."
                            : "Screening updated successfully."
            );

            openManageScreeningsView();

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());
        }
    }

    /**
     * Finds a screening date using its LocalDate value.
     *
     * @param pDate the date to find
     * @return the matching ScreeningDate, or null if not found
     */
    private ScreeningDate findScreeningDate(LocalDate pDate) {

        for (ScreeningDate screeningDate
                : ScreeningDateList.getScreeningDateList().getScreeningDates()) {

            if (screeningDate.getScreeningDate().equals(pDate)) {
                return screeningDate;
            }
        }

        return null;
    }

    /**
     * Collects all existing screenings from every scheduled date.
     *
     * @return a list containing all screenings
     */
    private List<Screening> getAllScreenings() {

        List<Screening> allScreenings = new ArrayList<>();

        for (ScreeningDate screeningDate
                : ScreeningDateList.getScreeningDateList().getScreeningDates()) {

            allScreenings.addAll(screeningDate.getScreenings());
        }

        return allScreenings;
    }

    /**
     * Returns to the Manage Screenings view.
     */
    @FXML
    private void handleBack() {
        openManageScreeningsView();
    }

    /**
     * Opens the Manage Screenings view and restores the selected movie.
     */
    private void openManageScreeningsView() {

        try {
            FXMLLoader loader = new FXMLLoader(
                    GrandViewApplication.class.getResource(
                            "managescreenings.fxml"
                    )
            );

            Parent view = loader.load();

            // Pass the selected movie to the Manage Screenings controller.
            ManageScreeningsController controller = loader.getController();
            controller.setMovie(this.movieComboBox.getValue());

            Stage stage = (Stage) backButton.getScene().getWindow();

            stage.setScene(new Scene(view));
            stage.setTitle("GrandView Theatre - Manage Screenings");
            stage.show();

        } catch (IOException | NullPointerException e) {
            showError(
                    "Unable to return to Manage Screenings."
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
        alert.setHeaderText("Schedule Screening");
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
        alert.setHeaderText("Schedule Screening");
        alert.setContentText(pMessage);
        alert.showAndWait();
    }
}
