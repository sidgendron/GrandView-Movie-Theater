package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.champlain.prog2.grandviewmovietheater.GrandViewApplication;
import org.champlain.prog2.grandviewmovietheater.Model.*;

import java.io.File;
import java.io.IOException;

/**
 * Represents the controller responsible for displaying the movie details and allowing the
 * manager to update a movie's information.
 *
 * @author Sydney Gendron
 */
public class MovieDetailsController {
    /**
     * Holds the Label for the movie title.
     */
    @FXML
    private Label aMovieTitleLabel;

    /**
     * Holds the ImageView for the movie cover.
     */
    @FXML
    private ImageView aMovieImageView;

    /**
     * Holds the TextField for the movie's length.
     */
    @FXML
    private TextField aLengthTextField;

    /**
     * Holds the TextField for the movie's language.
     */
    @FXML
    private TextField aLanguageTextField;

    /**
     * Holds the TextField for the movie's genre.
     */
    @FXML
    private TextField aGenreTextField;

    /**
     * Holds the TextArea for the movie's description.
     */
    @FXML
    private TextArea aDescriptionTextArea;

    /**
     * Holds the ComboBox for the available screening dates.
     */
    @FXML
    private ComboBox<ScreeningDate> aDateComboBox;

    /**
     * Holds the ComboBox for the available screening times.
     */
    @FXML
    private ComboBox<Screening> aTimeComboBox;

    /**
     * Holds the button used by managers to save their changes.
     */
    @FXML
    private Button aSaveButton;

    /**
     * Holds the movie being displayed.
     */
    private Movie aMovie;

    /**
     * Holds the user logged in.
     */
    private User aUser;

    /**
     * Holds the screening date selected by the user.
     */
    private ScreeningDate aSelectedDate;

    /**
     * Holds the screening time selected by the user.
     */
    private Screening aSelectedTime;

    /**
     * Initializes the controller.
     * It populates the time and date ComboBoxes.
     */
    @FXML
    public void initialize() {
        ScreeningDateList aScreeningDateList = ScreeningDateList.getScreeningDateList();

        this.aDateComboBox.setItems(aScreeningDateList.getScreeningDates());

        this.aDateComboBox.setOnAction(event -> {
            this.aSelectedDate = this.aDateComboBox.getValue();
            this.aSelectedTime = null;

            this.aTimeComboBox.getItems().clear();

            if (this.aSelectedDate != null) {
                showtimeAvailability();
            }
        });

        this.aTimeComboBox.setOnShowing(event -> {
            if (this.aDateComboBox.getValue() == null) {
                // This prevents the user from opening the time ComboBox if no date is selected.
                event.consume();

                Alert dateSelectionInformation = new Alert(Alert.AlertType.INFORMATION, "To see the list of showtimes for a movie, you must first select a date.");
                dateSelectionInformation.showAndWait();
            }
        });

        this.aTimeComboBox.setOnAction(event -> {
            this.aSelectedTime = this.aTimeComboBox.getValue();
        });
    }

    /**
     * Initializes the Movie Details view with the specified movie.
     * Additionally, it sets up the view according to the user logged in.
     *
     * @param pMovie Movie object for the movie being displayed.
     * @param pUser User object for the user logged in.
     */
    public void setMovieDetails(Movie pMovie, User pUser) {
        this.aMovie = pMovie;

        this.aUser = pUser;
        managerView(this.aUser);

        Image movieCover = new Image(new File(this.aMovie.getPosterPath()).toURI().toString());

        this.aMovieTitleLabel.setText(this.aMovie.getTitle());
        this.aMovieImageView.setImage(movieCover);
        this.aLengthTextField.setText(Integer.toString(this.aMovie.getMovieLength()));
        this.aLanguageTextField.setText(this.aMovie.getLanguage());
        this.aGenreTextField.setText(this.aMovie.getGenre());
        this.aDescriptionTextArea.setText(this.aMovie.getDescription());
    }

    /**
     * Checks if the user logged in is a manager.
     *
     * @param pUser User object to check for the user logged in.
     * @return True if the user is a manager, false otherwise.
     */
    private boolean isManager(User pUser) {
        return pUser.getType() == UserType.MANAGER;
    }

    /**
     * Sets up the page according to the user currently logged in.
     * Allows the manager to edit the movie's information and hides the save button from customers.
     *
     * @param pUser User object for the user logged in.
     */
    private void managerView(User pUser) {
        if (isManager(pUser)) {
            this.aLengthTextField.setEditable(true);
            this.aLanguageTextField.setEditable(true);
            this.aGenreTextField.setEditable(true);
            this.aDescriptionTextArea.setEditable(true);
            this.aSaveButton.setVisible(true);
            this.aSaveButton.setManaged(true);
        } else {
            this.aLengthTextField.setEditable(false);
            this.aLanguageTextField.setEditable(false);
            this.aGenreTextField.setEditable(false);
            this.aDescriptionTextArea.setEditable(false);
            this.aSaveButton.setVisible(false);
            this.aSaveButton.setManaged(false);
        }
    }

    /**
     * Only displays the screening times for the selected date that are available.
     */
    private void showtimeAvailability() {
        ObservableList<Screening> availableScreenings = FXCollections.observableArrayList();

        for (Screening screening : this.aSelectedDate.getScreenings()) {
            if (screening.getMovie().equals(this.aMovie) && screening.hasAvailableSeats()) {
                availableScreenings.add(screening);
            }
        }

        this.aTimeComboBox.setItems(availableScreenings);
    }

    /**
     * Validates and updates the movie details according to the changes made by the manager.
     * It ensures the changes do not create conflicts.
     *
     * @throws IllegalArgumentException If the movie length entered is 0 or below.
     */
    @FXML
    protected void onSaveButtonClick() {
        if (this.aLengthTextField.getText().isBlank()) {
            Alert invalidLengthError = new Alert(Alert.AlertType.ERROR, "The length text field cannot be left blank.\nPlease enter the movie's length and try again.");
            invalidLengthError.showAndWait();
            return;
        }

        if (this.aLanguageTextField.getText().isBlank()) {
            Alert invalidLanguageError = new Alert(Alert.AlertType.ERROR, "The language text field cannot be left blank.\nPlease enter the movie's language and try again.");
            invalidLanguageError.showAndWait();
            return;
        }

        if (this.aGenreTextField.getText().isBlank()) {
            Alert invalidGenreError = new Alert(Alert.AlertType.ERROR, "The genre text field cannot be left blank.\nPlease enter the movie's genre and try again.");
            invalidGenreError.showAndWait();
            return;
        }

        if (this.aDescriptionTextArea.getText().isBlank()) {
            Alert invalidDescriptionError = new Alert(Alert.AlertType.ERROR, "The description text area cannot be left blank.\nPlease enter the movie's description and try again.");
            invalidDescriptionError.showAndWait();
            return;
        }

        try {
            int length = Integer.parseInt(this.aLengthTextField.getText().trim());

            if (length <= 0) {
                throw new IllegalArgumentException("The movie length has to be greater than 0.");
            }

            ScreeningDateList.getScreeningDateList().validateScreenings(this.aMovie, length);

            this.aMovie.setMovieLength(length);
            this.aMovie.setLanguage(this.aLanguageTextField.getText().trim());
            this.aMovie.setGenre(this.aGenreTextField.getText().trim());
            this.aMovie.setDescription(this.aDescriptionTextArea.getText().trim());

            Alert successfulSaveAlert = new Alert(Alert.AlertType.INFORMATION, "The information was successfully updated!");
            successfulSaveAlert.show();

            PauseTransition delay = new PauseTransition(Duration.seconds(5));
            delay.setOnFinished(event -> successfulSaveAlert.close());
            delay.play();
        } catch (IllegalArgumentException e) {
            handleInputError(e);
        }
    }

    /**
     * Displays an error alert containing the specified input validation message.
     *
     * @param pException IllegalArgumentException for the error message.
     */
    private void handleInputError(IllegalArgumentException pException) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR, "Entered invalid data: " + pException.getMessage());
        errorAlert.showAndWait();
    }

    /**
     * Opens the Purchase Tickets view for the selected screening.
     *
     * @throws IOException If the Purchase Tickets fxml file cannot be loaded.
     */
    @FXML
    protected void onGetTicketsButtonClick() throws IOException {
        if (this.aSelectedTime == null) {
            Alert selectionError = new Alert(Alert.AlertType.ERROR, "To purchase tickets for the movie, first select a screening date and time.");
            selectionError.showAndWait();
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("purchase-tickets-view.fxml"));
        Parent view = fxmlLoader.load();
        PurchaseTicketsController controller = fxmlLoader.getController();
        controller.setPurchaseTickets(this.aMovie, this.aSelectedTime, this.aUser);
        Scene nextScene = new Scene(view, 650, 538);
        Stage nextStage = new Stage();
        nextStage.setScene(nextScene);
        nextStage.setTitle("Purchase Tickets: " + this.aMovie.getTitle());
        nextStage.initModality(Modality.WINDOW_MODAL);
        nextStage.initOwner(this.aMovieTitleLabel.getScene().getWindow());
        nextStage.showAndWait();
    }

    /**
     * Closes the Movie Details page and sends the user back to the previous page.
     */
    @FXML
    protected void onBackButtonClick() {
        Stage stage = (Stage) this.aMovieTitleLabel.getScene().getWindow();
        stage.close();
    }
}
