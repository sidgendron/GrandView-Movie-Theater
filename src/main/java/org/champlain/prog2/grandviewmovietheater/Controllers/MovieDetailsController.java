package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Modality;
import javafx.stage.Stage;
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

    private ScreeningDateList aScreeningDates;

    private ScreeningDate aScreenings;

    private ScreeningDate aSelectedDate;

    private Screening aSelectedTime;

    @FXML
    public void initialize() {
        this.aDateComboBox.setItems(this.aScreeningDates.getScreeningDates());

        this.aDateComboBox.setOnAction(event -> {
            this.aSelectedDate = this.aDateComboBox.getValue();

            this.aTimeComboBox.getItems().clear();

            if (this.aSelectedDate != null) {
                this.aTimeComboBox.setItems(this.aScreenings.getScreenings());
            }
        });

        this.aTimeComboBox.setOnAction(event -> {
            if (this.aSelectedDate == null) {
                Alert dateSelectionError = new Alert(Alert.AlertType.ERROR, "To see the list of showtimes for a movie, you must first select a date.");
                dateSelectionError.showAndWait();
            } else {
                this.aSelectedTime = this.aTimeComboBox.getValue();
            }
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

    public User getUserLoggedIn() {
        return this.aUser;
    }

    private void managerView(User pUser) {
        if (isManager(pUser)) {
            this.aLengthTextField.setEditable(true);
            this.aLanguageTextField.setEditable(true);
            this.aGenreTextField.setEditable(true);
            this.aDescriptionTextArea.setEditable(true);
            this.aSaveButton.setVisible(true);
        } else {
            this.aLengthTextField.setEditable(false);
            this.aLanguageTextField.setEditable(false);
            this.aGenreTextField.setEditable(false);
            this.aDescriptionTextArea.setEditable(false);
            this.aSaveButton.setVisible(false);
        }
    }

    @FXML
    protected void onLogOutButtonClick() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(GrandViewApplication.class.getResource("loginmanager.fxml"));
        Parent view = fxmlLoader.load();
        LoginManagerController controller = fxmlLoader.getController();
        Scene nextScene = new Scene(view, 500, 500);
        Stage nextStage = new Stage();
        nextStage.setScene(nextScene);
        nextStage.setTitle("Login");
        nextStage.initModality(Modality.WINDOW_MODAL);
        nextStage.initOwner(this.aMovieTitleLabel.getScene().getWindow());
        nextStage.showAndWait();

        this.aUser = controller.getUserLoggedIn();
        this.managerView(this.aUser);
    }

    @FXML
    protected void onSaveButtonClick() {
        if (this.aLengthTextField.getText() == null) {
            Alert invalidLengthError = new Alert(Alert.AlertType.ERROR, "The length text field cannot be left blank.\nPlease enter the movie's length and try again.");
            invalidLengthError.showAndWait();
        }

        if (this.aLanguageTextField.getText() == null) {
            Alert invalidLanguageError = new Alert(Alert.AlertType.ERROR, "The language text field cannot be left blank.\nPlease enter the movie's language and try again.");
            invalidLanguageError.showAndWait();
        }

        if (this.aGenreTextField.getText() == null) {
            Alert invalidGenreError = new Alert(Alert.AlertType.ERROR, "The genre text field cannot be left blank.\nPlease enter the movie's genre and try again.");
            invalidGenreError.showAndWait();
        }

        if (this.aDescriptionTextArea.getText() == null) {
            Alert invalidDescriptionError = new Alert(Alert.AlertType.ERROR, "The description text area cannot be left blank.\nPlease enter the movie's description and try again.");
            invalidDescriptionError.showAndWait();
        }

        try {
            this.aMovie.setMovieLength(Integer.parseInt(this.aLengthTextField.getText()));
            this.aMovie.setLanguage(this.aLanguageTextField.getText());
            this.aMovie.setGenre(this.aGenreTextField.getText());
            this.aMovie.setDescription(this.aDescriptionTextArea.getText());
        } catch (IllegalArgumentException e) {
            handleInputError(e);
        }
    }

    private void handleInputError(IllegalArgumentException pException) {
        Alert errorAlert = new Alert(Alert.AlertType.ERROR, "Entered invalid data: " + pException.getMessage());
        errorAlert.showAndWait();
    }

    @FXML
    protected void onGetTicketsButtonClick(ActionEvent pEvent) throws IOException {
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

        this.aUser = controller.getUserLoggedIn();
    }

    @FXML
    protected void onBackButtonClick() {
        Stage stage = (Stage) this.aMovieTitleLabel.getScene().getWindow();
        stage.close();
    }
}
