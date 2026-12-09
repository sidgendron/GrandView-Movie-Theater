package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.champlain.prog2.grandviewmovietheater.Model.*;

public class PurchaseTicketsController {
    @FXML
    private Label aMovieTitleLabel;

    @FXML
    private ImageView aMovieImageView;

    @FXML
    private Text aScreeningDateAndTimeText;

    @FXML
    private Text aChildTicketPriceText;

    @FXML
    private Text aAdultTicketPriceText;

    private Movie aMovie;

    private User aUser;

    private Screening aScreening;

    private TicketType aTicketType;

    private final ObservableList<TicketType> aSelectedTickets = FXCollections.observableArrayList();

    public void setPurchaseTickets(Movie pMovie, Screening pScreening, User pUser) {
        this.aMovie = pMovie;
        this.aScreening = pScreening;
        this.aUser = pUser;

        Image movieCover = new Image(this.aMovie.getPosterPath());

        this.aMovieTitleLabel.setText(this.aMovie.getTitle());
        this.aMovieImageView.setImage(movieCover);
        this.aScreeningDateAndTimeText.setText(this.aScreening.getScreeningDate().toString() + ", from " + aScreening.getFormattedScreeningTime());

        this.aTicketType = new TicketType(this.aScreening.getStartDateTime());
        this.aChildTicketPriceText.setText(String.format("$%.2f", this.aTicketType.getChildTicket()));
        this.aAdultTicketPriceText.setText(String.format("$%.2f", this.aTicketType.getAdultTicket()));
    }

    @FXML
    protected void onAddChildTicketButtonClick() {
        this.addTicket(AdmissionType.CHILD);
    }

    @FXML
    protected void onAddAdultTicketButtonClick() {
        this.addTicket(AdmissionType.ADULT);
    }

    private void addTicket(AdmissionType pAdmissionType) {
        if (this.aSelectedTickets.size() >= this.aScreening.getAvailability()) {
            Alert availabilityError = new Alert(Alert.AlertType.ERROR, "There are not enough available seats for this screening.");
            availabilityError.showAndWait();
            return;
        }

        TicketType ticket = new TicketType(this.aScreening.getStartDateTime(), pAdmissionType);

        this.aSelectedTickets.add(ticket);

        Alert addedTicketAlert = new Alert(Alert.AlertType.INFORMATION, "The ticket was successfully added to the purchase!");
        addedTicketAlert.show();

        PauseTransition delay = new PauseTransition(Duration.seconds(5));
        delay.setOnFinished(event -> addedTicketAlert.close());
        delay.play();
    }

    @FXML
    protected void onPurchaseButtonClick() {
        Alert information = new Alert(Alert.AlertType.INFORMATION, "Finalizing purchases online is not available yet due to provider issues. We apologize for the inconvenience.");
        information.showAndWait();
    }


    @FXML
    protected void onBackButtonClick() {
        Stage stage = (Stage) this.aMovieTitleLabel.getScene().getWindow();
        stage.close();
    }
}
