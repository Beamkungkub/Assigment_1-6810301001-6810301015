package th.ac.cdti.rottenpotatoes.domain;

/**
 * A registered user of Rotten Potatoes.
 *
 * @param name the display name of the moviegoer
 * @param email the email address of the moviegoer
 */
public record Moviegoer(String name, String email) {

  /**
   * Validates the moviegoer's email address before creation.
   *
   * @throws IllegalArgumentException if {@code email} is null or does not contain {@code @}
   */
  public Moviegoer {
    if (email == null || !email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}
