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
     * Saves the collection of screening dates.
     */
    private static final ObservableList<ScreeningDate> aScreeningDates = FXCollections.observableArrayList();

    /**
     * Private constructor to prevent instantiation outside the class.
     */
    private ScreeningDateList() { }

    /**
     * Returns the collection of screening dates.
     *
     * @return The list of screening dates as an unmodifiable list.
     */
    public static ObservableList<ScreeningDate> getScreeningDates() {
        return FXCollections.unmodifiableObservableList(aScreeningDates);
    }

    /**
     * Add a date to the list of screening dates.
     *
     * @param pScreeningDate ScreeningDate object for the date to add.
     * @throws IllegalArgumentException If the screening date is null.
     */
    public static void addScreeningDate(ScreeningDate pScreeningDate) {
        if (pScreeningDate == null) {
            throw new IllegalArgumentException("The screening date cannot be null.");
        }

        aScreeningDates.add(pScreeningDate);
    }

    /**
     * Remove a date from the list of screening dates.
     * .
     * @param pScreeningDate ScreeningDate object for the date to remove.
     * @throws IllegalArgumentException If the screening date is null.
     */
    public static void removeScreeningDate(ScreeningDate pScreeningDate) {
        if (pScreeningDate == null) {
            throw new IllegalArgumentException("The screening date cannot be null.");
        }

        aScreeningDates.remove(pScreeningDate);
    }
}
