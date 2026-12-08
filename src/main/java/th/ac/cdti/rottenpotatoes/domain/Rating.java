package th.ac.cdti.rottenpotatoes.domain;

/**
 * Motion Picture Association (MPAA) content rating categories.
 */
public enum Rating {
  G("G"),
  PG("PG"),
  PG13("PG-13"),
  R("R"),
  NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  /**
   * Returns the display label of this rating.
   *
   * @return the formatted rating label
   */
  public String label() {
    return label;
  }

  /**
   * Parses a rating from its display label.
   *
   * @param label the display label (for example, {@code "PG-13"})
   * @return the matching {@link Rating}
   * @throws IllegalArgumentException if {@code label} does not match any rating
   */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }
}
