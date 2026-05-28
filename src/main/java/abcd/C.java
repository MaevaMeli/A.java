package abcd;

public class C extends B {

  public C() {

    this.a = 50;
    this.b = 0;
  }

  @Override
  public void increase(int summand) {

    b = b + summand;
  }

  public int getValue(int faktor) {

    return (a - b) * faktor;
  }

  @Override
  public String asText() {

    return "C: " + (a - b);
  }
















}
