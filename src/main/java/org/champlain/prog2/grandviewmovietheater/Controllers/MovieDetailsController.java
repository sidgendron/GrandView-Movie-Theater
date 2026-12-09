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

import java.io.IOException;

public class MovieDetailsController {
    @FXML
    private Label aMovieTitleLabel;

    @FXML
    private ImageView aMovieImageView;

    @FXML
    private TextField aLengthTextField;

    @FXML
    private TextField aLanguageTextField;

    @FXML
    private TextField aGenreTextField;

    @FXML
    private TextArea aDescriptionTextArea;

    @FXML
    private ComboBox<ScreeningDate> aDateComboBox;

    @FXML
    private ComboBox<Screening> aTimeComboBox;

    @FXML
    private Button aSaveButton;

    private Movie aMovie;

    private User aUser;

    private ScreeningDate aSelectedDate;

    private Screening aSelectedTime;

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

    public void setMovieDetails(Movie pMovie, User pUser) {
        this.aMovie = pMovie;

        this.aUser = pUser;
        managerView(this.aUser);

        Image movieCover = new Image(this.aMovie.getPosterPath());

        this.aMovieTitleLabel.setText(this.aMovie.getTitle());
        this.aMovieImageView.setImage(movieCover);
        this.aLengthTextField.setText(Integer.toString(this.aMovie.getMovieLength()));
        this.aLanguageTextField.setText(this.aMovie.getLanguage());
        this.aGenreTextField.setText(this.aMovie.getGenre());
        this.aDescriptionTextArea.setText(this.aMovie.getDescription());
    }

    private boolean isManager(User pUser) {
        return pUser.getType() == UserType.MANAGER;
    }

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

    private void showtimeAvailability() {
        ObservableList<Screening> availableScreenings = FXCollections.observableArrayList();

        for (Screening screening : this.aSelectedDate.getScreenings()) {
            if (screening.getMovie().equals(this.aMovie) && screening.hasAvailableSeats()) {
                availableScreenings.add(screening);
            }
        }

        this.aTimeComboBox.setItems(availableScreenings);
    }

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

    private void handleInputError(IllegalArgumentException pException) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR, "Entered invalid data: " + pException.getMessage());
        errorAlert.showAndWait();
    }

    @FXML
    protected void onGetTicketsButtonClick() throws IOException {
        if (this.aSelectedDate == null || this.aSelectedTime == null) {
            Alert selectionError = new Alert(Alert.AlertType.ERROR, "To purchase tickets for the movie, first select a screening date and time.");
            selectionError.showAndWait();
            return;
        }

        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("purchase-tickets.fxml"));
        Parent view = fxmlLoader.load();
        PurchaseTicketsController controller = fxmlLoader.getController();
        controller.setPurchaseTickets(this.aMovie, this.aSelectedDate, this.aSelectedTime, this.aUser);
        Scene nextScene = new Scene(view, 500, 500);
        Stage nextStage = new Stage();
        nextStage.setScene(nextScene);
        nextStage.setTitle("Purchase Tickets: " + this.aMovie.getTitle());
        nextStage.initModality(Modality.WINDOW_MODAL);
        nextStage.initOwner(this.aMovieTitleLabel.getScene().getWindow());
        nextStage.showAndWait();
    }

    @FXML
    protected void onBackButtonClick() {
        Stage stage = (Stage) this.aMovieTitleLabel.getScene().getWindow();
        stage.close();
    }
}
