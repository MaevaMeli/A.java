package catalog4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BookTest {

  /**
   * Enthält Buch, das getestet wird.
   */
  Book book;

  /**
   * Testdaten aufbauen.
   */
  @BeforeEach
  void setUp() {

    book = new Book("Asterix der Gallier", "Uderzo", 9.80f, 1965);
  }

  /**
   * Testet Methode getSearchText der Klasse Book.
   * <p>
   * getSearchText ist protected in der Klasse Book und hier nur deshalb testbar, weil sich beide
   * Klassen im selben Paket befinden. In der Praxis wäre dies häufig nicht der Fall.
   * <p>
   * Schlechte Lösung: Man deklariert die Methode als public.
   * <p>
   * Gute Lösung: Man definiert, einzig zu Testzwecken, eine Unterklasse von Book und überschreibt
   * dort die geerbte Methode als public und mit dem Methodenrumpf <code>return
   * super.getSearchText()</code>. Im Test arbeitet man dann mit einem Objekt der abgeleiteten
   * Klasse.
   */
  @Test
  void testGetSearchText() {

    assertEquals("Asterix der Gallier Uderzo", book.getSearchText());
  }

  @Test
  void testGetSearchText2() {

    assertEquals("Titel ", new Book("Titel", "", 10, 1965)
        .getSearchText());
  }

  /**
   * Testet Methode asText der Klasse Book.
   */
  @Test
  void testAsText() {

    assertEquals("Asterix der Gallier; Uderzo; 1965; €9.8", book.asText());
  }






}
