package abcd;

public abstract class zeichenobjekt {
   public boolean istGroesser ( zeichenobjekt r ){
    return this.flaeche() < r.flaeche() ;


   }
   public abstract double flaeche();

}
