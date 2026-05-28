package catalog4;

import catalog3.Catalog;
import catalog3.CatalogItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testklasse für Methoden der Klasse Catalog.
 */
public class CatalogTest {


  /**
   * Enthält Katalog, der getestet wird.
   */
  Catalog catalog;

  /**
   * Enthält Artikel des Katalogs.
   */
  CatalogItem item1;

  /**
   * Enthält Artikel des Katalogs.
   */
  CatalogItem item2;

  /**
   * Testdaten aufbauen.
   */
  @BeforeEach
  void setUp() {

    catalog = new Catalog();

    /*
     * Zur Verwendung der Klasse MockCatalogItem siehe Kommentar in der Klasse CatalogItemTest.
     */
    item1 = new MockCatalogItem("a1");
    item2 = new MockCatalogItem("a2");

    catalog.add(item1);
    catalog.add(item2);
  }

  /**
   * Testet Methode getHits der Klasse Catalog. Erwartet: 2 Treffer.
   */
  @Test
  void testGetHits2() {

    assertArrayEquals(new CatalogItem[]{item1, item2}, catalog.getHits("a"));
  }

  /**
   * Testet Methode getHits der Klasse Catalog. Erwartet: 1 Treffer.
   */
  @Test
  void testGetHits1() {

    assertArrayEquals(new CatalogItem[]{item1}, catalog.getHits("a1"));
  }

  /**
   * Testet Methode getHits der Klasse Catalog. Erwartet: 0 Treffer.
   */
  @Test
  void testGetHits0() {

    assertArrayEquals(new CatalogItem[]{}, catalog.getHits("b"));
  }

  /**
   * Testet Methode getContentAsText der Klasse Catalog.
   */
  @Test
  void testGetContentAsText() {

    assertEquals("a1\na2\n", catalog.getContentAsText());
  }













































}
