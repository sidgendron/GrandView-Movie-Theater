package org.champlain.prog2.grandviewmovietheater.Model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ScreeningDateList {
    private static ObservableList<ScreeningDate> aScreeningDates;

    private ScreeningDateList() { }

    public static ObservableList<ScreeningDate> getScreeningDates() {
        if (aScreeningDates == null) {
            aScreeningDates = FXCollections.observableArrayList();
        }

        return aScreeningDates;
    }

    public void addScreeningDate(ScreeningDate pScreeningDate) {
        if (pScreeningDate == null) {
            throw new IllegalArgumentException("The screening date cannot be null.");
        }

        aScreeningDates.add(pScreeningDate);
    }
    
    public void removeScreeningDate(ScreeningDate pScreeningDate) {
        if (pScreeningDate == null) {
            throw new IllegalArgumentException("The screening date cannot be null.");
        }

        aScreeningDates.remove(pScreeningDate);
    }
}
