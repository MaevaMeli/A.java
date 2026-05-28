package catalog1;

/**
 * A catalog of books. It provides basic operations for adding books, searching for books and
 * outputting the content of the catalog.
 */
public class Catalog {


  /**
   * Initial capacity of the array in which the books of the catalog are stored.
   */
  private static final int INITIAL_CAPACITY = 5;

  /**
   * Additional capacity when the array where books are stored needs to be increased.
   */
  private static final int ADDITIONAL_CAPACITY = 10;

  /**
   * Books of this catalog.
   */
  private Book[] books;

  /**
   * Number of books in this catalog.
   */
  private int numberBooks;

  /**
   * Creates an empty catalog.
   */
  public Catalog() {

    books = new Book[INITIAL_CAPACITY];
    numberBooks = 0;
  }

  /**
   * Adds the given book to this catalog.
   *
   * @param book the book which is added to this catalog
   */
  public void add(Book book) {

    if (numberBooks == books.length) {
      this.enlargeArray();
    }

    books[numberBooks] = book;
    numberBooks++;
  }

  /**
   * Enlarges the array where the books of the catalog are stored by {@link #ADDITIONAL_CAPACITY}
   * components.
   */
  private void enlargeArray() {

    Book[] moreBooks = new Book[books.length + ADDITIONAL_CAPACITY];
    System.arraycopy(books, 0, moreBooks, 0, books.length);
    books = moreBooks;
  }

  /**
   * Returns a multiline text with the content of this catalog. Each line contains a book. The books
   * are ordered as they were added to the catalog.
   *
   * @return the content of this catalog as multiline text
   */
  public String getContentAsText() {

    String text = "";

    /*
     * Concatenate the text descriptions of all books.
     */
    for (int i = 0; i < numberBooks; i++) {
      text = text + books[i].asText() + "\n";
    }

    return text;
  }

  /**
   * Returns the number of books that match the given search pattern.
   *
   * @param searchPattern pattern for which matching books are searched for
   * @return the number of matching books
   */
  private int getNumHits(String searchPattern) {

    int numHits = 0;

    for (int i = 0; i < numberBooks; i++) {
      if (books[i].matches(searchPattern)) {
        numHits++;
      }
    }

    return numHits;
  }

  /**
   * Returns the books that match the given search pattern.
   *
   * @param searchPattern pattern for which matching books are searched for
   * @return the matching books
   */
  public Book[] getHits(String searchPattern) {

    /*
     * Create array for matching books.
     */
    Book[] hits = new Book[this.getNumHits(searchPattern)];

    int hitIndex = 0;

    /*
     * Iterate through the array of books and copy matching books in array of hits.
     */
    for (int i = 0; i < numberBooks; i++) {
      if (books[i].matches(searchPattern)) {
        hits[hitIndex] = books[i];
        hitIndex++;
      }
    }

    return hits;


  }
}
