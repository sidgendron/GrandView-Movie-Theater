package org.champlain.prog2.grandviewmovietheater.Model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Represents the list of screening dates.
 *
 * @author Sydney Gendron
 */
public class ScreeningDateList {
    /**
     * Saves the single instance of the ScreeningDateList class.
     */
    private static ScreeningDateList aInstance;

    /**
     * Saves the collection of screening dates.
     */
    private final ObservableList<ScreeningDate> aScreeningDates;

    /**
     * Private constructor to prevent instantiation outside the class.
     */
    private ScreeningDateList() {
        this.aScreeningDates = FXCollections.observableArrayList();
    }

    /**
     * Get the single instance of the ScreeningDateList class.
     * Additionally, if the instance doesn't exist yet, it is created.
     *
     * @return The single instance of the class as a ScreeningDateList object.
     */
    public static ScreeningDateList getScreeningDateList() {
        if (aInstance == null) {
            aInstance = new ScreeningDateList();
        }

        return aInstance;
    }

    /**
     * Get the collection of screening dates.
     *
     * @return The list of screening dates as an unmodifiable list.
     */
    public ObservableList<ScreeningDate> getScreeningDates() {
        return FXCollections.unmodifiableObservableList(aScreeningDates);
    }

    /**
     * Add a date to the list of screening dates.
     *
     * @param pScreeningDate ScreeningDate object for the date to add.
     * @throws IllegalArgumentException If the screening date is null.
     * @throws IllegalArgumentException If the screening date already exists.
     */
    public void addScreeningDate(ScreeningDate pScreeningDate) {
        if (pScreeningDate == null) {
            throw new IllegalArgumentException("The screening date cannot be null.");
        }

        if (this.aScreeningDates.contains(pScreeningDate)) {
            throw new IllegalArgumentException("This screening date already exists, it cannot be added twice!");
        }

        this.aScreeningDates.add(pScreeningDate);
    }

    /**
     * Check if the movie's updated length causes any of its screenings to become invalid.
     *
     * @param pMovie Movie object for the movie being updated.
     * @param pMovieLength int value for the updated movie length.
     * @throws IllegalArgumentException If the movie is null.
     */
    public void validateScreenings(Movie pMovie, int pMovieLength) {
        if (pMovie == null) {
            throw new IllegalArgumentException("The movie cannot be null.");
        }

        for (ScreeningDate screeningDate : this.aScreeningDates) {
            for (Screening screening : screeningDate.getScreenings()) {
                if (screening.getMovie().equals(pMovie)) {
                    screeningDate.validateScreeningLength(screening, pMovieLength);
                }
            }
        }
    }

    /**
     * Remove a date from the list of screening dates.
     * .
     * @param pScreeningDate ScreeningDate object for the date to remove.
     * @throws IllegalArgumentException If the screening date is null.
     */
    public void removeScreeningDate(ScreeningDate pScreeningDate) {
        if (pScreeningDate == null) {
            throw new IllegalArgumentException("The screening date cannot be null.");
        }

        this.aScreeningDates.remove(pScreeningDate);
    }
}
