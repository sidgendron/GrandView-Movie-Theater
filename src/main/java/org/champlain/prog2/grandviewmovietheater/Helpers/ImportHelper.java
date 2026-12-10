package org.champlain.prog2.grandviewmovietheater.Helpers;
import org.champlain.prog2.grandviewmovietheater.Model.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;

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
     * <p>The initial collection includes 8 movies from different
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

            // ======================================================
            // MOVIE 5 - THE DEVIL WEARS PRADA
            // ======================================================

            Movie theDevilWearsPrada = new Movie(
                    5,
                    "The Devil Wears Prada",
                    "Comedy-Drama",
                    "English",
                    109,
                    "Andy Sachs is a recent college graduate who lands a job as an assistant to Miranda Priestly, " +
                            "the powerful and demanding editor-in-chief of a major fashion magazine. Although Andy " +
                            "knows very little about the fashion industry, she soon discovers that succeeding in this " +
                            "competitive workplace requires more than hard work. As the pressure increases, she must " +
                            "decide how much she is willing to sacrifice for her career.",
                    ImportHelper.class.getResource("/org/champlain/prog2/grandviewmovietheater/Images/movie5.png").toExternalForm()
            );

            movieList.addMovie(theDevilWearsPrada);


         // ======================================================
         // MOVIE 6 - MYSTERIOUS SKIN
         // ======================================================

            Movie mysteriousSkin = new Movie(
                    6,
                    "Mysterious Skin",
                    "Drama",
                    "English",
                    99,
                    "Years after a troubling experience during their childhood, two young men follow very different " +
                            "paths as they try to understand their past. Brian struggles with missing memories, while " +
                            "Neil attempts to move forward with his life. Their stories eventually connect, exploring " +
                            "the lasting effects of childhood trauma, memory, identity, and the search for understanding.",
                    ImportHelper.class.getResource("/org/champlain/prog2/grandviewmovietheater/Images/movie6.png").toExternalForm()
            );

            movieList.addMovie(mysteriousSkin);


            // ======================================================
            // MOVIE 7 - DISTURBIA
            // ======================================================

            Movie disturbia = new Movie(
                    7,
                    "Disturbia",
                    "Thriller",
                    "English",
                    105,
                    "After getting into trouble, teenager Kale Brecht is placed under house arrest and must remain " +
                            "at home. With limited ways to entertain himself, he begins watching the activities of his " +
                            "neighbours. What starts as harmless curiosity soon turns into a frightening mystery when " +
                            "Kale becomes convinced that someone living nearby may be hiding a dangerous secret.",
                    ImportHelper.class.getResource("/org/champlain/prog2/grandviewmovietheater/Images/movie7.png").toExternalForm()
            );

            movieList.addMovie(disturbia);


            // ======================================================
            // MOVIE 8 - THE HUNGER GAMES
            // ======================================================

            Movie theHungerGames = new Movie(
                    8,
                    "The Hunger Games",
                    "Science Fiction",
                    "English",
                    142,
                    "In a dystopian future, the nation of Panem forces each of its districts to send young representatives " +
                            "to participate in an annual televised competition. When her younger sister is selected, " +
                            "Katniss Everdeen volunteers to take her place. Alongside fellow tribute Peeta Mellark, " +
                            "Katniss must face difficult challenges while questioning the authority and cruelty of the " +
                            "society controlling the competition.",
                    ImportHelper.class.getResource("/org/champlain/prog2/grandviewmovietheater/Images/movie8.png").toExternalForm()
            );

            movieList.addMovie(theHungerGames);

            createScreenings(movieList);
        }

        return movieList;
    }

    private static void createScreenings(MovieList pMovieList) {
        ScreeningDateList screeningDateList = ScreeningDateList.getScreeningDateList();

        // Make sure the default screenings aren't being duplicated.
        if (!screeningDateList.getScreeningDates().isEmpty()) {
            return;
        }

        ScreeningRoom room1 = new ScreeningRoom(1, 50);
        ScreeningRoom room2 = new ScreeningRoom(2, 50);
        ScreeningRoom room3 = new ScreeningRoom(3, 50);
        ScreeningRoom room4 = new ScreeningRoom(4, 50);
        ScreeningRoom room5 = new ScreeningRoom(5, 50);

        LocalDate date = LocalDate.now();
        LocalDate saturday = date.with(TemporalAdjusters.next(DayOfWeek.SATURDAY));
        LocalDate sunday = saturday.plusDays(1);
        LocalDate monday = sunday.plusDays(1);

        ScreeningDate saturdayScreenings = new ScreeningDate(saturday);
        ScreeningDate sundayScreenings = new ScreeningDate(sunday);
        ScreeningDate mondayScreenings = new ScreeningDate(monday);

        screeningDateList.addScreeningDate(saturdayScreenings);
        screeningDateList.addScreeningDate(sundayScreenings);
        screeningDateList.addScreeningDate(mondayScreenings);

        for (int i = 0; i < pMovieList.getMovies().size(); i++) {
            Movie movie = pMovieList.getMovies().get(i);

            ScreeningRoom room;
            LocalTime weekendTime;
            LocalTime weekTime;

            if (i == 0 || i == 4) {
                room = room1;
            } else if (i == 1 || i == 5) {
                room = room2;
            } else if (i == 2 || i == 6) {
                room = room3;
            } else if (i == 3) {
                room = room4;
            } else {
                room = room5;
            }

            if (i < 4) {
                weekendTime = LocalTime.of(10, 0);
                weekTime = LocalTime.of(15, 0);
            } else {
                weekendTime = LocalTime.of(13, 0);
                weekTime = LocalTime.of(18, 0);
            }

            saturdayScreenings.addScreening(new Screening(movie, saturdayScreenings, weekendTime, room));
            sundayScreenings.addScreening(new Screening(movie, sundayScreenings, weekendTime, room));
            mondayScreenings.addScreening(new Screening(movie, mondayScreenings, weekTime, room));
        }
    }
}

