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
 * @author Keren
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
     * genres, including drama, action, comedy, and science fiction.</p>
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
            // MOVIE 1 - CHIWAWA
            // ======================================================

            Movie chiwawa = new Movie(
                    1,
                    "Chiwawa",
                    "Drama",
                    "Japanese",
                    104,
                    "Chiwawa follows a group of young friends living in "
                            + "Tokyo whose seemingly carefree lifestyle hides "
                            + "complicated relationships, personal struggles, and "
                            + "uncertainties about their identities. The story "
                            + "explores friendship, youth culture, social "
                            + "expectations, and the differences between how people "
                            + "present themselves to others and how they feel "
                            + "inside. Through its characters and their "
                            + "interactions, the film presents a reflection on "
                            + "modern urban life and the search for belonging.",
                    null
            );

            movieList.addMovie(chiwawa);

            // ======================================================
            // MOVIE 2 - AVENGERS: DOOMSDAY
            // ======================================================

            Movie avengersDoomsday = new Movie(
                    2,
                    "Avengers: Doomsday",
                    "Superhero / Action / Science Fiction",
                    "English",
                    0,
                    "Avengers: Doomsday is an upcoming superhero film set in the "
                            + "Marvel Cinematic Universe. The story brings together "
                            + "different heroes and teams as they face a major threat "
                            + "that could affect the future of their world. The film "
                            + "features the return of familiar Marvel characters and "
                            + "introduces new connections between different superhero "
                            + "groups. With its large-scale conflict, powerful characters, "
                            + "and unexpected alliances, the movie continues the wider "
                            + "Marvel storyline and explores the challenges of protecting "
                            + "the world when the heroes face an enemy unlike anything "
                            + "they have encountered before.",
                    null
            );

            movieList.addMovie(avengersDoomsday);

            // ======================================================
            // MOVIE 3 - THE DEVIL WEARS PRADA
            // ======================================================

            Movie devilWearsPrada = new Movie(
                    3,
                    "The Devil Wears Prada",
                    "Comedy / Drama",
                    "English",
                    109,
                    "The Devil Wears Prada follows Andy Sachs, a young "
                            + "journalism graduate who lands a job as an assistant "
                            + "to Miranda Priestly, the powerful and demanding "
                            + "editor of a major fashion magazine. Although Andy "
                            + "has little interest in the fashion industry at "
                            + "first, she gradually becomes immersed in its "
                            + "competitive environment. As she faces demanding "
                            + "expectations and challenging professional situations, "
                            + "she must consider what success means to her and "
                            + "how much she is willing to change to achieve her "
                            + "career ambitions. The film explores ambition, "
                            + "workplace pressure, friendship, and personal values.",
                    null
            );

            movieList.addMovie(devilWearsPrada);

            // ======================================================
            // MOVIE 4 - THE HUNGER GAMES
            // ======================================================

            Movie hungerGames = new Movie(
                    4,
                    "The Hunger Games",
                    "Science Fiction / Adventure",
                    "English",
                    142,
                    "The Hunger Games takes place in Panem, a society "
                            + "divided into districts and controlled by a powerful "
                            + "government. Every year, young representatives from "
                            + "each district are selected to participate in a "
                            + "televised competition designed to reinforce the "
                            + "government's authority. When Katniss Everdeen "
                            + "volunteers to take her younger sister's place, she "
                            + "must enter an unfamiliar and highly challenging "
                            + "environment. Alongside the other participants, "
                            + "she faces difficult decisions that test her "
                            + "strength, intelligence, and determination. The "
                            + "film explores survival, inequality, courage, "
                            + "sacrifice, and resistance against oppression.",
                    null
            );

            movieList.addMovie(hungerGames);

            // MOVIE 5 - THE PRINCESS DIARIES
            Movie princessDiaries = new Movie(
                    5,
                    "The Princess Diaries",
                    "Comedy / Family / Romance",
                    "English",
                    115,
                    "The Princess Diaries follows Mia Thermopolis, an ordinary "
                            + "teenager living in San Francisco who discovers that she "
                            + "is actually the princess of a small European country. "
                            + "Her life changes when her grandmother, Queen Clarisse, "
                            + "visits and begins preparing her for royal responsibilities. "
                            + "Mia struggles to balance school, friendships, family, and "
                            + "her unexpected royal identity. As she learns about the "
                            + "world of royalty, she also discovers the importance of "
                            + "confidence, responsibility, and staying true to herself.",
                    null
            );
            movieList.addMovie(princessDiaries);


            // MOVIE 6 - SHREK
            Movie shrek = new Movie(
                    6,
                    "Shrek",
                    "Animation / Comedy / Fantasy",
                    "English",
                    90,
                    "Shrek is an animated comedy about an ogre who enjoys living "
                            + "alone in his peaceful swamp. His quiet life is interrupted "
                            + "when several fairy-tale characters are sent to live on his "
                            + "property. To get his home back, Shrek makes a deal with "
                            + "Lord Farquaad and agrees to rescue Princess Fiona from a "
                            + "tower guarded by a dragon. During the journey, he is joined "
                            + "by a talkative donkey who becomes his unexpected companion. "
                            + "The adventure explores friendship, acceptance, and looking "
                            + "beyond appearances through humour and memorable characters.",
                    null
            );
            movieList.addMovie(shrek);


           // MOVIE 7 - TANGLED
            Movie tangled = new Movie(
                    7,
                    "Tangled",
                    "Animation / Adventure / Musical",
                    "English",
                    100,
                    "Tangled is an animated adventure about Rapunzel, a young "
                            + "princess who has spent her entire life hidden inside a "
                            + "tower because of her magical golden hair. Curious about "
                            + "the world outside, she dreams of discovering the mysterious "
                            + "lights that appear in the sky every year on her birthday. "
                            + "When a charming thief named Flynn Rider unexpectedly enters "
                            + "her tower, Rapunzel convinces him to help her explore the "
                            + "outside world. Together, they experience exciting adventures "
                            + "and learn about trust, courage, independence, and the "
                            + "importance of discovering one's true identity.",
                    null
            );
            movieList.addMovie(tangled);
        }

        return movieList;
    }
}

