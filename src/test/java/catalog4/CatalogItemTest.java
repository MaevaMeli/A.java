package catalog4;

//import catalog3.CatalogItem;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.assertFalse;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
///**
// * Testklasse für Methoden der Klasse CatalogItem.
// * <p>
// * Da die Klasse CatalogItem abstrakt ist, wird zum Test eine konkrete Unterklasse benötigt. Die
// * Klasse Book ist dazu zwar prinzipiell geeignet, jedoch würden dann zwangsläufig die Methoden der
// * Klasse Book mitgetestet.
// * <p>
// * Falls ein Test fehlschlägt, ist dann nicht unmittelbar zu erkennen, in welcher Klasse die Ursache
// * liegt.
// * <p>
// * Deshalb nutzt man - einzig zu Testzwecken - eine "Attrappe" eines CatalogItem. Ein Objekt der
// * Klasse MockCatalogItem ist solch ein spezieller CatalogItem mit einem trivialem Verhalten.
// */
//public class CatalogItemTest {
//
//  CatalogItem catalogItem;
//
//  /**
//   * Testdaten aufbauen.
//   */
//  @BeforeEach
//  void setUp() {
//
//    catalogItem = new MockCatalogItem("das diebesgut");
//  }
//
//  /**
//   * Testet Methode matches der Klasse CatalogItem.
//   */
//  @Test
//  void testMatchesSkipWord() {
//
//    /*
//     * Es gibt ein Wort, das mit "da" beginnt. Das ist jedoch ein skip word.
//     */
//    assertFalse(catalogItem.matches("da"));
//  }
//
//  /**
//   * Testet Methode matches der Klasse CatalogItem.
//   */
//  @Test
//  void testMatchesWord() {
//
//    /*
//     * Es gibt ein Wort, das mit "die" beginnt und es ist kein skip word.
//     */
//    assertTrue(catalogItem.matches("die"));
//  }
//
//  /**
//   * Testet Methode matches der Klasse CatalogItem.
//   */
//  @Test
//  void testMatchesNoWord() {
//
//    /*
//     * Es gibt kein Wort, das mit "tatort" beginnt.
//     */
//    assertFalse(catalogItem.matches("tatort"));
//  }




//}
