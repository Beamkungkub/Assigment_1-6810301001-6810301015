package th.ac.cdti.rottenpotatoes.domain;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

/**
 * An immutable catalog of movies supporting filtering, sorting, and title lookup.
 */
public final class MovieCatalog {

  private final List<Movie> movies;

  /**
   * Creates a catalog containing a defensive copy of the given movies.
   *
   * @param movies the list of movies to include in the catalog
   * @throws IllegalArgumentException if two movies have the same title ignoring case
   */
  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
    checkRep();
  }

  private void checkRep() {
    Set<String> seen = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
    for (Movie movie : movies) {
      if (!seen.add(movie.title())) {
        throw new IllegalArgumentException("duplicate movie title: " + movie.title());
      }
    }
  }

  /**
   * Returns all movies matching the given rating, sorted alphabetically by title.
   *
   * @param rating the rating to filter by
   * @return a sorted list of matching movies
   */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .sorted()
        .toList(); // ใช้ compareTo ของ Movie
  }

  /**
   * Returns all movie titles sorted alphabetically ignoring case.
   *
   * @return a sorted list of movie titles
   */
  public List<String> titlesSorted() {
    return movies.stream().sorted().map(Movie::title).toList();
  }

  /**
   * Returns the most recently released movies up to the specified limit.
   *
   * @param limit the maximum number of movies to return
   * @return a list of movies ordered from newest to oldest
   */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit)
        .toList();
  }

  /**
   * Finds the first movie whose title matches the given title ignoring case.
   *
   * @param title the title to search for
   * @return an {@link Optional} containing the matching movie, or empty if none found
   */
  public Optional<Movie> findByTitle(String title) {
    return movies.stream()
        .filter(movie -> movie.title().equalsIgnoreCase(title))
        .findFirst();
  }

  /**
   * Finds all movies that have the given rating.
   *
   * @param rating the rating to search for, or {@code null} to get every movie
   * @return a list of the matching movies, sorted by title for a consistent display
   */
  public List<Movie> findByRating(Rating rating) {
    List<Movie> result = new ArrayList<>();
    if (rating == null) {
      // No filter requested: return everything so the caller never gets a surprise.
      result.addAll(movies);
      return result;
    }
    for (Movie movie : movies) {
      if (movie.rating().label().equals(rating.label())) {
        result.add(movie);
      }
    }
    // Keep the same order as byRating so both methods look the same on the page.
    result.sort(Comparator.comparing(Movie::title, String.CASE_INSENSITIVE_ORDER));
    return result;
  }
}
