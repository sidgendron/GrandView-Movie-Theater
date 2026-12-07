package org.champlain.prog2.grandviewmovietheater.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.champlain.prog2.grandviewmovietheater.Model.*;

public class MovieDetailsController {
    @FXML
    private Button aLogOutButton;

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

    @FXML
    private Button aGetTicketsButton;

    @FXML
    private Button aBackButton;

    private Movie aMovie;

    private User aUser;

    public void setMovieDetails(Movie pMovie, User pUser) {
        this.aMovie = pMovie;

        Image movieCover = new Image(this.aMovie.getPosterPath());

        this.aMovieTitleLabel.setText(this.aMovie.getTitle());
        this.aMovieImageView.setImage(movieCover);
        this.aLengthTextField.setText(Integer.toString(this.aMovie.getMovieLength()));
        this.aLanguageTextField.setText(this.aMovie.getLanguage());
        this.aGenreTextField.setText(this.aMovie.getGenre());
        this.aDescriptionTextArea.setText(this.aMovie.getDescription());
        this.aDateComboBox.setItems()
    }
}
