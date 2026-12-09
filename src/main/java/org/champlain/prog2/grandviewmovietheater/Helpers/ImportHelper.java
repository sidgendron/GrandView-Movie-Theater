package org.champlain.prog2.grandviewmovietheater.Helpers;
import org.champlain.prog2.grandviewmovietheater.Model.*;

/**
 * The {@code ImportHelper} class is a utility class responsible for
 * constructing and returning a preconfigured movie collection used
 * in the GMV application.
 *
 * <p>This class creates a selection of movies containing information
 * such as their title, genre, language, runtime, description, and
 * poster path. The movies are stored in the application's
 * {@link MovieList}.</p>
 *
 * <p>The generated movie collection is used throughout the application
 * to allow customers to browse movies and managers to schedule screenings.</p>
 *
 * <p>Example usage:</p>
 * <pre>{@code
 * MovieList movieList = ImportHelper.createMovieList();
 *
 * System.out.println(movieList.getMovies().size());
 * }</pre>
 *
 * @author Keren, Sydney
 * @version 1.0
 */
public final class ImportHelper {

    /**
     * Prevents instantiation of this utility class.
     */
    private ImportHelper() {
    }

    /**
     * Creates and returns a {@link MovieList} containing a
     * preconfigured collection of movies.
     *
     * <p>The initial collection includes four movies from different
     * genres, including action, comedy, and fantasy.</p>
     *
     * <p>The movies are only imported when the movie list is empty,
     * preventing the default collection from being added repeatedly
     * when the method is called more than once.</p>
     *
     * @return an initialized {@link MovieList} containing the default movies
     */
    public static MovieList createMovieList() {

        MovieList movieList = MovieList.getMovieList();

        // ==========================================================
        // DEFAULT MOVIES
        // ==========================================================

        if (movieList.getMovies().isEmpty()) {

            // ======================================================
            // MOVIE 1 - PIRATES OF THE CARIBBEAN: DEAD MAN'S CHEST
            // ======================================================

            Movie piratesOfTheCaribbean = new Movie(
                    1,
                    "Pirates of the Caribbean: Dead Man's Chest",
                    "Action",
                    "English",
                    151,
                    "Captain Jack Sparrow has a blood debt to pay: he owes his soul to ghastly Davy Jones unless" +
                               " he can cheat death — and eternal damnation — by seizing the fabled \"Dead Man's Chest.\" Tremble" +
                               " in terror as the mighty \"Kraken\" roars from the ocean depths to split planks, crush hulls and snap" +
                               " bones. Contains tobacco depictions.",
                    ImportHelper.class.getResource("/org/champlain/prog2/grandviewmovietheater/Images/movie1.png").toExternalForm()
            );

            movieList.addMovie(piratesOfTheCaribbean);

            // ======================================================
            // MOVIE 2 - BEVERLY HILLS CHIHUAHUA 3: VIVA LA FIESTA!
            // ======================================================

            Movie beverlyHillsChihuahua = new Movie(
                    2,
                    "Beverly Hills Chihuahua 3: Viva la Fiesta!",
                    "Comedy",
                    "English",
                    89,
                    "Papi is back and ready to party...and you're invited to this ultimate celebration of friendship and family!" +
                               " Join Papi (George Lopez) and his two- and four-legged family as they move into a posh Beverly Hills hotel, complete" +
                               " with a luxurious doggy spa. But there’s trouble in puppy paradise when Rosa, the littlest member of the pack, feels" +
                               " less special than ever. Now it’s up to Papi to help Rosa find – and celebrate – her inner strength, which turns out to" +
                               " be bigger than she ever dreamed. Overflowing with laughter, love and excitement, this is tail-wagging fun for the whole" +
                               " family.",
                    ImportHelper.class.getResource("/org/champlain/prog2/grandviewmovietheater/Images/movie2.png").toExternalForm()
            );

            movieList.addMovie(beverlyHillsChihuahua);

            // ======================================================
            // MOVIE 3 - ALL DOGS GO TO HEAVEN
            // ======================================================

            Movie allDogsGoToHeaven = new Movie(
                    3,
                    "All Dogs Go To Heaven",
                    "Fantasy",
                    "English",
                    84,
                    "Charles B. Barkin, a roguish German Shepherd, has the charm of a con man and the heart of a marshmallow. Out for revenge" +
                               " against his double-crossing former partner, a Pit Bull known as Carface, Charlie finds himself guardian to a lonely little" +
                               " orphan named Anne-Marie whose ability to talk to animals leads this unlikely pair on an adventure packed with thrills, laughs," +
                               " tears and true love.",
                    ImportHelper.class.getResource("/org/champlain/prog2/grandviewmovietheater/Images/movie3.png").toExternalForm()
            );

            movieList.addMovie(allDogsGoToHeaven);

            // ======================================================
            // MOVIE 4 - MINIONS & MONSTERS
            // ======================================================

            Movie minionsAndMonsters = new Movie(
                    4,
                    "Minions & Monsters",
                    "Comedy",
                    "English",
                    90,
                    "“Minions & Monsters” is the third Minions prequel and seventh entry in the Despicable Me franchise. The film follows James, Henry," +
                               " Ed, and other Minions as they navigate early Hollywood, struggle with the transition from silent films to sound, and inadvertently" +
                               " summon monsters using a spellbook from a former villain.",
                    ImportHelper.class.getResource("/org/champlain/prog2/grandviewmovietheater/Images/movie4.png").toExternalForm()
            );

            movieList.addMovie(minionsAndMonsters);
        }

        return movieList;
    }
}

