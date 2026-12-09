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
     * If it doesn't yet exist, it is created.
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
     */
    public void addScreeningDate(ScreeningDate pScreeningDate) {
        if (pScreeningDate == null) {
            throw new IllegalArgumentException("The screening date cannot be null.");
        }

        this.aScreeningDates.add(pScreeningDate);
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
