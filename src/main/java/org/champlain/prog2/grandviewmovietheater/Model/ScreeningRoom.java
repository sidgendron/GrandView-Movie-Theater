package org.champlain.prog2.grandviewmovietheater.Model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Represents a screening room in the movie theatre.
 *
 * <p>Each room has a room number and a capacity that can be
 * modified by the manager.</p>
 *
 * @author Keren
 */
public class ScreeningRoom {

    private final int aRoomNumber;
    private int aCapacity;

    /**
     * Creates a screening room.
     *
     * @param pRoomNumber the room number
     * @param pCapacity the maximum number of seats
     */
    public ScreeningRoom(int pRoomNumber, int pCapacity) {

        if (pRoomNumber < 1 || pRoomNumber > 5) {
            throw new IllegalArgumentException(
                    "Room number must be between 1 and 5.");
        }

        this.aRoomNumber = pRoomNumber;
        this.setCapacity(pCapacity);
    }

    /**
     * Returns the room number.
     *
     * @return the room number
     */
    public int getRoomNumber() {
        return this.aRoomNumber;
    }

    /**
     * Returns the room capacity.
     *
     * @return the maximum number of seats
     */
    public int getCapacity() {
        return this.aCapacity;
    }

    /**
     * Changes the room capacity.
     *
     * @param pCapacity the new capacity
     */
    public void setCapacity(int pCapacity) {

        if (pCapacity <= 0) {
            throw new IllegalArgumentException(
                    "Room capacity must be greater than zero.");
        }

        this.aCapacity = pCapacity;
    }

    /**
     * Checks whether a screening can take place in this room
     * without overlapping another screening.
     *
     * @param pScreening the screening to check
     * @param pScreenings the existing screenings
     * @return true if the room is available, false otherwise
     */
    public boolean isAvailable(Screening pScreening,
                               List<Screening> pScreenings) {

        if (pScreening == null || pScreenings == null) {
            return false;
        }

        for (Screening existingScreening : pScreenings) {

            if (existingScreening == null || existingScreening == pScreening) {
                continue;
            }

            if (existingScreening.getScreeningRoom().getRoomNumber()
                    == this.aRoomNumber) {

                LocalDateTime newStart = pScreening.getStartDateTime();
                LocalDateTime newEnd = pScreening.getEndDateTime();

                LocalDateTime existingStart =
                        existingScreening.getStartDateTime();

                LocalDateTime existingEnd =
                        existingScreening.getEndDateTime();

                boolean overlaps = newStart.isBefore(existingEnd)
                        && newEnd.isAfter(existingStart);

                if (overlaps) {
                    return false;
                }
            }
        }

        return true;
    }
    
    /**
     * Returns a string representation of the screening room.
     *
     * @return the room number and its capacity
     */
    @Override
    public String toString() {
        return "Room " + this.aRoomNumber
                + " (Capacity: " + this.aCapacity + ")";
    }
}
