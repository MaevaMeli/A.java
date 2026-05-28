package abcd;

public class rectangle extends zeichenobjekt {
  protected double longueur;
  protected double largeur;

  public rectangle(double longueur, double largeur) {
    this.longueur = longueur;
    this.largeur = largeur;
  }

  @Override
  public double flaeche() {
    return longueur*largeur;
  }

}
