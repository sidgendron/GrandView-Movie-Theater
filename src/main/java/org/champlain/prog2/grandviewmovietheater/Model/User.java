package org.champlain.prog2.grandviewmovietheater.Model;

import java.util.regex.Pattern;

/**
 * Represents a user of GVM.
 *
 * A user can be a customer or a manager.
 *
 * @author Keren
 */
public class User {

    /**
     * The unique ID assigned to the user.
     */
    private final int aUserId;
    /**
     * The user's email address.
     */
    private String aEmail;

    /**
     * The user's password.
     */
    private String aPassword;

    /**
     * The type of user.
     */
    private final UserType aType;

    /**
     * Creates a customer by default.
     *
     * @param pUserId the user's unique ID
     * @param pEmail the user's email address
     * @param pPassword the user's password
     */
    public User(int pUserId, String pEmail, String pPassword) {
        this(pUserId, pEmail, pPassword, UserType.CUSTOMER);
    }

    /**
     * Creates a user with the provided information and allow you to choose the type
     *
     * @param pUserId the user's unique ID
     * @param pEmail the user's email address
     * @param pPassword the user's password
     *  @param pType the user's type
     * @throws IllegalArgumentException if the ID or any other value is invalid
     */
    public User(int pUserId,String pEmail, String pPassword, UserType pType) {

        if (pUserId <= 0) {
            throw new IllegalArgumentException(
                    "User ID must be greater than 0.");
        }
        if (pType == null) {
            throw new IllegalArgumentException(
                    "User type cannot be null.");
        }

        this.aUserId = pUserId;
        this.aType = pType;

        this.setEmail(pEmail);
        this.setPassword(pPassword);
    }

    /**
     * Gets the user's unique ID.
     *
     * @return the user's ID
     */
    public int getUserId() {
        return this.aUserId;
    }
    /**
     * Gets the user's email address.
     *
     * @return the user's email address
     */
    public String getEmail() {
        return this.aEmail;
    }

    /**
     * Updates the user's email address.
     *
     * @param pEmail the new email address
     * @throws IllegalArgumentException if the email address is invalid
     */
    public void setEmail(String pEmail) {

        // Check that the email is not null, blank or too long.
        if (pEmail == null || pEmail.isBlank() || pEmail.length() > 254) {
            throw new IllegalArgumentException(
                    "Email must contain between 1 and 254 characters.");
        }

        // Check that the email follows the required format.
        String emailRegex = "^[A-Za-z0-9]+([._%+-]?[A-Za-z0-9]+)*"
                + "@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";

        Pattern emailPattern = Pattern.compile(emailRegex);

        if (!emailPattern.matcher(pEmail).matches()) {
            throw new IllegalArgumentException(
                    "Please enter a valid email address.");
        }

        this.aEmail = pEmail;
    }

    /**
     * Gets the user's password.
     *
     * @return the user's password
     */
    public String getPassword() {
        return this.aPassword;
    }

    /**
     * Updates the user's password.
     *
     * @param pPassword the new password
     * @throws IllegalArgumentException if the password is null or blank
     */
    public void setPassword(String pPassword) {

        if (pPassword == null || pPassword.isBlank()) {
            throw new IllegalArgumentException(
                    "Password cannot be empty.");
        }

        this.aPassword = pPassword;
    }

    /**
     * Gets the user's type.
     *
     * @return the user's type
     */
    public UserType getType() {
        return this.aType;
    }
}