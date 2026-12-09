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

/**
 * Represents the controller responsible for managing the Purchase Tickets view.
 *
 * @author Sydney Gendron
 */
public class PurchaseTicketsController {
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
     * Holds the Text for the screening date and time.
     */
    @FXML
    private Text aScreeningDateAndTimeText;

    /**
     * Holds the Text for the child ticket price.
     */
    @FXML
    private Text aChildTicketPriceText;

    /**
     * Holds the Text for the adult ticket price.
     */
    @FXML
    private Text aAdultTicketPriceText;

    /**
     * Holds the movie associated with the selected screening. It cannot be null.
     */
    private Movie aMovie;

    /**
     * Holds the user purchasing tickets. It cannot be null.
     */
    private User aUser;

    /**
     * Holds the screening. It cannot be null.
     */
    private Screening aScreening;

    /**
     * Holds the list of tickets selected by the user.
     */
    private final ObservableList<TicketType> aSelectedTickets = FXCollections.observableArrayList();

    /**
     * Initializes the Purchase Tickets view with the movie, screening, and user.
     *
     * @param pMovie Movie object for the movie associated with the screening.
     * @param pScreening Screening object for the screening.
     * @param pUser User object for the user purchasing tickets.
     * @throws IllegalArgumentException If the movie, screening, or user is null.
     */
    public void setPurchaseTickets(Movie pMovie, Screening pScreening, User pUser) {
        if (pMovie == null || pScreening == null || pUser == null) {
            throw new IllegalArgumentException("The movie, screening and user cannot be null.");
        }

        this.aMovie = pMovie;
        this.aScreening = pScreening;
        this.aUser = pUser;

        Image movieCover = new Image(this.aMovie.getPosterPath());

        this.aMovieTitleLabel.setText(this.aMovie.getTitle());
        this.aMovieImageView.setImage(movieCover);
        this.aScreeningDateAndTimeText.setText(this.aScreening.getScreeningDate().toString() + ", from " + aScreening.getFormattedScreeningTime());

        TicketType ticketType = new TicketType(this.aScreening.getStartDateTime());
        this.aChildTicketPriceText.setText(String.format("$%.2f", ticketType.getChildTicket()));
        this.aAdultTicketPriceText.setText(String.format("$%.2f", ticketType.getAdultTicket()));
    }

    /**
     * Adds a ticket of the child admission type when the user clicks the button.
     */
    @FXML
    protected void onAddChildTicketButtonClick() {
        this.addTicket(AdmissionType.CHILD);
    }

    /**
     * Adds a ticket of the adult admission type when the user clicks the button.
     */
    @FXML
    protected void onAddAdultTicketButtonClick() {
        this.addTicket(AdmissionType.ADULT);
    }

    /**
     * Adds a ticket of the specified admission type to the list of selected tickets.
     *
     * @param pAdmissionType AdmissionType value for the admission type of the ticket.
     * @throws IllegalArgumentException If the admission type is null.
     */
    private void addTicket(AdmissionType pAdmissionType) {
        if (pAdmissionType == null) {
            throw new IllegalArgumentException("The admission type cannot be null.");
        }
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

    /**
     * Opens the Purchase page to finalize the purchase.
     * This functionality is currently unavailable.
     */
    @FXML
    protected void onPurchaseButtonClick() {
        Alert information = new Alert(Alert.AlertType.INFORMATION, "Finalizing purchases online is not available yet due to provider issues. We apologize for the inconvenience.");
        information.showAndWait();
    }

    /**
     * Closes the Purchase Tickets view and sends the user back to the previous page.
     */
    @FXML
    protected void onBackButtonClick() {
        Stage stage = (Stage) this.aMovieTitleLabel.getScene().getWindow();
        stage.close();
    }
}
