package catalog4;

import catalog3.CatalogItem;

/**
 * Ein Objekt dieser Klasse repräsentiert eine Attrappe eines CatalogItem. Objekte dieser Klasse
 * enthalten einen String, um sie anhand ihrer Inhalte unterscheidbar zu machen.
 * <p>
 * Diese Klasse wird zum Test der Klasse CatalogItem benötigt.
 * <p>
 * Siehe Kommentar zur Klasse CatalogItemTest.
 */
public class MockCatalogItem extends CatalogItem {


  /**
   * Text dieses Artikels.
   */
  private final String text;

  /**
   * Erzeugt ein Objekt dieser Klasse für den angegebenen Text.
   *
   * @param text Text dieses Artikels
   */
  public MockCatalogItem(String text) {

    /*
     * Oberklasse hat nur diesen Konstruktor.
     */
    super(0.0f);
    this.text = text;
  }

  @Override
  public String asText() {

    return this.getSearchText();
  }

  /**
   * Liefert den Text dieses Artikels als Suchtext.
   *
   * @return Suchtext dieses Artikels
   */
  @Override
  protected String getSearchText() {

    return text;
  }



































}
