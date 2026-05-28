package catalog3;

import java.util.StringTokenizer;

/**
 * A catalog item with only a few and very basic descriptive attributes.
 */
public abstract class CatalogItem {
  /**
   * The check whether this catalog item matches a search pattern is based on the words in the item
   * search text. However, the words in the following array are skipped if they appear in the search
   * text.
   */
  private static final String[] SKIP_WORDS = new String[]{"der", "die", "das", "und", "oder"};

  /**
   * Price of this catalog item.
   */
  private final float price;

  /**
   * Creates a catalog item with the given price.
   *
   * @param price price of the item
   */
  protected CatalogItem(float price) {

    this.price = price;
  }

  /**
   * Returns whether the given word appears in the field of skip words.
   *
   * @param word the word that is checked to find out if it is a skip word
   * @return {@code true} if the given word is a skip word
   */
  private static boolean isSkipWord(String word) {

    int i = 0;
    while ((i < SKIP_WORDS.length) && !SKIP_WORDS[i].equalsIgnoreCase(word)) {
      i++;
    }
    return (i < SKIP_WORDS.length);
  }

  /**
   * Returns whether this catalog item matches the given search pattern. This is the case if any
   * word in the item search text which is no skip word begins with the search pattern.
   *
   * @param searchPattern pattern which is compared to the words in the item search text
   * @return {@code true} if the book matches the search pattern
   */
  public boolean matches(String searchPattern) {

    /*
     * StringTokenizer verwenden, da die einzelnen Wörter des Suchtexts untersucht werden müssen.
     */
    StringTokenizer st = new StringTokenizer(this.getSearchText());

    /*
     * Gibt an, ob ein passendes Wort aus dem Titel gefunden wurde.
     */
    boolean matchFound = false;

    /*
     * Wörter des Titels mit Suchbegriff vergleichen.
     */
    while (st.hasMoreTokens() && !matchFound) {
      String token = st.nextToken();
      if (token.startsWith(searchPattern) && !isSkipWord(token)) {
        matchFound = true;
      }
    }

    return matchFound;
  }

  /**
   * Returns the price of this catalog item
   *
   * @return the price of the item
   */
  protected float getPrice() {

    return price;
  }

  /**
   * Returns a textual description of this catalog item.
   *
   * @return a textual description of this catalog item
   */
  public abstract String asText();

  /**
   * Returns the search text of this catalog item. The search text is used to determine whether the
   * catalog item matches a search pattern.
   *
   * @return the search text of the catalog item
   */
  protected abstract String getSearchText();
}















































