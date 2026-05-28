package catalog4;

import catalog3.CatalogItem;

/**
 * A book with only a few and very basic descriptive attributes.
 */
public class Book extends CatalogItem  {


  /**
   * Title of this book.
   */
  private final String title;

  /**
   * Author of this book.
   */
  private final String author;

  /**
   * Year of publication of this book.
   */
  private final int yearOfPublication;

  /**
   * Creates a book with the given attributes.
   *
   * @param title             title of the book
   * @param author            author of the book
   * @param price             price of the book
   * @param yearOfPublication year of publication of the book
   */
  public Book(String title, String author, float price, int yearOfPublication) {

    super(price);
    this.title = title;
    this.author = author;
    this.yearOfPublication = yearOfPublication;
  }

  /**
   * Returns a textual description of this book. The description is a concatenation of title,
   * author, year of publication, and price separated by a semicolon.
   *
   * @return a textual description of this book
   */
  @Override
  public String asText() {

    return (title + "; " + author + "; " + yearOfPublication + "; €" + getPrice());
  }

  /**
   * {@inheritDoc}
   * The search text of this book is the concatenation of the title and the author.
   *
   * @return the concatenation of the title and the author, separated by a space
   */
  @Override
  protected String getSearchText() {

    return (title + " " + author);
  }



























}
