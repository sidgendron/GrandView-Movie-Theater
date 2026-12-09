package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.text.Text;
import org.champlain.prog2.grandviewmovietheater.Model.*;

import java.time.LocalTime;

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

    private ObservableList<TicketType> aChosenTickets;

    @FXML
    public void setPurchaseTickets(Movie pMovie, Screening pScreening, User pUser) {
        this.aMovie = pMovie;
        this.aScreening = pScreening;
        this.aUser = pUser;

        Image movieCover = new Image(this.aMovie.getPosterPath());

        this.aMovieTitleLabel.setText(this.aMovie.getTitle());
        this.aMovieImageView.setImage(movieCover);
        this.aScreeningDateAndTimeText.setText(this.aScreening.getScreeningDate().toString() + ", from " + aScreening.getFormattedScreeningTime());

        this.aTicketType = new TicketType(this.aScreening.getStartDateTime());
        this.aChildTicketPriceText.setText("$" + this.aTicketType.getChildTicket());
        this.aAdultTicketPriceText.setText("$" + this.aTicketType.getAdultTicket());
    }

    @FXML
    protected void onAddChildTicketButtonClick() {

    }
}

