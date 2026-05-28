package abcd;

public class B extends A  {


  public int b;  // bewusst nicht private; siehe Klasse A

  public B() {

    this.a = 0;
    this.b = 100;
  }

  @Override
  public int getValue() {

    return b * super.getValue();
  }

  public String asText() {

    return "B: " + (a + b);
  }




























}
