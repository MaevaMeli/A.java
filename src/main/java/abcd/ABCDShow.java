package abcd;

public class ABCDShow {

  /**
   * Wendet Methoden auf Objekte der Klassen A, B, C und D an. Die Methoden sind teilweise in den
   * jeweiligen Klassen definiert, teilweise von Oberklassen geerbt.
   */
  private static void testeVererbung() {

    A a = new A();
    B b = new B();
    C c = new C();
    D d = new D();

    a.increase(5);
    System.out.println(a.getValue());
    System.out.println();

    b.increase(5);  // geerbt von A
    System.out.println(b.getValue());  // geerbte Methode überschrieben
    System.out.println(b.asText());
    System.out.println();

    c.increase(5);  // geerbte Methode überschrieben
    System.out.println(c.getValue());  // geerbt von B
    System.out.println(c.getValue(2));
    System.out.println(c.asText());  // geerbte Methode überschrieben
    System.out.println();

    d.increase(5);  // geerbt von A
    System.out.println(d.getValue());  // geerbt von A
    System.out.println();
  }

  /**
   * Wendet die Methode gibWert auf Objekte der Klassen A und B an und zeigt so die Wirkung von
   * Methodenaufrufen mit super, denn gibWert in der Klasse B enthält einen solchen Aufruf.
   */
  private static void testeSuper() {

    A a = new A();
    B b = new B();

    a.increase(10);
    System.out.println(a.getValue());

    b.increase(20);  // es wird geerbte Methode aus A ausgeführt
    System.out.println(b.getValue());
  }

  /**
   * Wendet Methoden auf Objekte der Klassen A, B und C an, die sich alle in einer Variablen des
   * Typs A befinden. Dadurch wird die Wirkung von dynamischem Binden gezeigt.
   */
  private static void testeDynamischesBinden() {

    A a;

    a = new A();
    a.increase(5);
    System.out.println(a.getValue());
    System.out.println();

    a = new B();
    a.increase(5);  // geerbte Methode aus A
    System.out.println(a.getValue());  // überschriebene Methode aus B
    System.out.println();

    a = new C();
    a.increase(5);  // überschriebene Methode aus C
    System.out.println(a.getValue());  // geerbte Methode aus B
    System.out.println();
  }

  /**
   * Prints values of some calls to the methods of this class to the screen.
   *
   * @param args not used
   */
  public static void main(String[] args) {

    testeVererbung();
    testeSuper();
    testeDynamischesBinden();
  }



























}
