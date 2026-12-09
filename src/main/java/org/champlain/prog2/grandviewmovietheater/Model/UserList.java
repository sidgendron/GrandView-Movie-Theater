package org.champlain.prog2.grandviewmovietheater.Model;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Stores and manages all GMV user accounts.
 *
 * @author Keren
 */
public class UserList {

    private static UserList aUserList;

    private final ObservableList<User> aUsers;

    /**
     * Creates the user list.
     */
    private UserList() {

        this.aUsers = FXCollections.observableArrayList();

        // Create the default manager account.
        Manager manager = Manager.getManager(
                1,
                "manager@grandview.ca",
                "view1234"
        );

        this.aUsers.add(manager);
    }

    /**
     * Returns the singleton instance.
     *
     * @return the UserList instance
     */
    public static UserList getUserList() {

        if (aUserList == null) {
            aUserList = new UserList();
        }

        return aUserList;
    }

    /**
     * Returns all registered users.
     *
     * @return observable list of users
     */
    public ObservableList<User> getUsers() {
        return this.aUsers;
    }

    /**
     * Adds a new user to the list.
     *
     * @param pUser the user to add
     */
    public void addUser(User pUser) {

        if (pUser == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }

        if (getUserByEmail(pUser.getEmail()) != null) {
            throw new IllegalArgumentException("This email is already registered.");
        }

        if (pUser.getType() == UserType.MANAGER) {
            throw new IllegalArgumentException("A manager account already exists.");
        }

        this.aUsers.add(pUser);
    }

    /**
     * Finds a user using their email.
     *
     * @param pEmail the email to search for
     * @return the matching user, or null if not found
     */
    public User getUserByEmail(String pEmail) {

        for (User user : this.aUsers) {

            if (user.getEmail().equalsIgnoreCase(pEmail)) {
                return user;
            }
        }

        return null;
    }

    /**
     * Authenticates a user using their email and password.
     *
     * @param pEmail the user's email
     * @param pPassword the user's password
     * @return the authenticated user, or null if invalid
     */
    public User authenticate(String pEmail, String pPassword) {

        User user = getUserByEmail(pEmail);

        if (user != null && user.getPassword().equals(pPassword)) {
            return user;
        }

        return null;
    }

    /**
     * Finds a user using their ID.
     *
     * @param pId the ID to search for
     * @return the matching user, or null if not found
     */
    public User getUserById(int pId) {

        for (User user : this.aUsers) {

            if (user.getUserId() == pId) {
                return user;
            }
        }

        return null;
    }

    public int getNewUserId() {
        int max = 0;

        for (User user : aUsers) {
            if (user.getUserId() > max)
                max = user.getUserId();
        }

        return max;
    }
}

