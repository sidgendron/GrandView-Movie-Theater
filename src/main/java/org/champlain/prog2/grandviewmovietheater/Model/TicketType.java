package org.champlain.prog2.grandviewmovietheater.Model;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

/**
 * Determines ticket prices based on the screening day and admission type.
 *
 * @author Keren
 */
public class TicketType {

    private static final double CHILD_ADMISSION = 0.6;

    private double aChildTicket;
    private double aAdultTicket;
    private AdmissionType aAdmissionType;

    /**
     * Creates ticket prices based on the screening date.
     *
     * @param pScreeningDateTime the screening date and time
     * @throws IllegalArgumentException if the date is null
     */
    public TicketType(LocalDateTime pScreeningDateTime) {
        if (pScreeningDateTime == null) {
            throw new IllegalArgumentException(
                    "The screening day cannot be null.");
        }

        DayOfWeek screeningDay = pScreeningDateTime.getDayOfWeek();

        if (screeningDay == DayOfWeek.SATURDAY
                || screeningDay == DayOfWeek.SUNDAY) {
            weekendAdmission();
        } else {
            weekAdmission();
        }
    }

    /**
     * Creates a ticket for a specific admission type.
     *
     * @param pScreeningDateTime the screening date and time
     * @param pAdmissionType the admission category
     */
    public TicketType(LocalDateTime pScreeningDateTime,
                      AdmissionType pAdmissionType) {
        this(pScreeningDateTime);

        if (pAdmissionType == null) {
            throw new IllegalArgumentException(
                    "The admission type cannot be null.");
        }

        this.aAdmissionType = pAdmissionType;
    }

    /**
     * Sets weekend ticket prices.
     */
    private void weekendAdmission() {
        this.aAdultTicket = 15.00;
        this.aChildTicket = this.aAdultTicket * CHILD_ADMISSION;
    }

    /**
     * Sets weekday ticket prices.
     */
    private void weekAdmission() {
        this.aAdultTicket = 10.00;
        this.aChildTicket = this.aAdultTicket * CHILD_ADMISSION;
    }

    /**
     * Gets the price for the selected admission type.
     *
     * @param pAdmissionType the admission category
     * @return the ticket price
     */
    public double getTicketPrice(AdmissionType pAdmissionType) {
        if (pAdmissionType == null) {
            throw new IllegalArgumentException(
                    "The admission type cannot be null.");
        }

        if (pAdmissionType == AdmissionType.ADULT) {
            return this.aAdultTicket;
        }

        return this.aChildTicket;
    }

    /**
     * Gets the adult ticket price.
     *
     * @return the adult ticket price
     */
    public double getAdultTicket() {
        return this.aAdultTicket;
    }

    /**
     * Gets the child ticket price.
     *
     * @return the child ticket price
     */
    public double getChildTicket() {
        return this.aChildTicket;
    }

    /**
     * Gets the admission type of this ticket.
     *
     * @return the admission type
     */
    public AdmissionType getAdmissionType() {
        return this.aAdmissionType;
    }

    /**
     * Gets the price of this ticket.
     *
     * @return the selected ticket price
     */
    public double getPrice() {
        return getTicketPrice(this.aAdmissionType);
    }
}
