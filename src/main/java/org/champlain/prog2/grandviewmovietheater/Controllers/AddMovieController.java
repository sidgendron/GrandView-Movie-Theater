package org.champlain.prog2.grandviewmovietheater.Model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Singleton list of all movies available at GMV.
 * Only one instance of the class exists in the whole application
 * so all classes share the same movie collection.
 *
 * @author Keren
 */
public class MovieList {

    /**
     * The single instance of this class.
     */
    private static MovieList aInstance;

    /**
     * The list of movies. Observable so the ListView updates automatically.
     */
    private final ObservableList<Movie> aMovies;

    /**
     * Private constructor to prevent creating another instance.
     */
    private MovieList() {
        this.aMovies = FXCollections.observableArrayList();
    }

    /**
     * Gets the single instance of MovieList, creating it if needed.
     *
     * @return the single MovieList instance
     */
    public static MovieList getMovieList() {
        if (aInstance == null) {
            aInstance = new MovieList();
        }
        return aInstance;
    }

    /**
     * Gets the observable list of movies.
     *
     * @return the list of movies
     */
    public ObservableList<Movie> getMovies() {
        return this.aMovies;
    }

    /**
     * Adds a movie to the list.
     *
     * @param pMovie the movie to add
     * @throws IllegalArgumentException if the movie is null or
     * a movie with the same ID already exists
     */
    public void addMovie(Movie pMovie) {
        if (pMovie == null) {
            throw new IllegalArgumentException(
                    "Movie cannot be null.");
        }

        if (getMovieById(pMovie.getMovieId()) != null) {
            throw new IllegalArgumentException(
                    "A movie with ID " + pMovie.getMovieId()
                            + " already exists.");
        }

        this.aMovies.add(pMovie);
    }

    /**
     * Removes a movie from the list.
     *
     * @param pMovie the movie to remove
     * @throws IllegalArgumentException if the movie is null
     */
    public void removeMovie(Movie pMovie) {
        if (pMovie == null) {
            throw new IllegalArgumentException(
                    "Movie cannot be null.");
        }

        this.aMovies.remove(pMovie);
    }

    /**
     * Finds a movie by its ID.
     *
     * @param pMovieId the ID to look for
     * @return the movie with that ID, or null if not found
     */
    public Movie getMovieById(int pMovieId) {
        for (Movie movie : this.aMovies) {
            if (movie.getMovieId() == pMovieId) {
                return movie;
            }
        }

        return null;
    }

    /**
     * Gets the number of movies in the list.
     *
     * @return the number of movies
     */
    public int size() {
        return this.aMovies.size();
    }

    /**
     * Clears all movies.
     */
    public void clear() {
        this.aMovies.clear();
    }
}
