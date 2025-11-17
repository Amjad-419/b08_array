// b07_methode
// h_tostring

public class Kuh
{
   private String name;
   private int    milchleistung;

   public Kuh(String name)
   {
      this.name = name;
   }

   public void setMlichleistung(int milchleistung)
   {
      this.milchleistung = milchleistung;
   }

   public String getName()
   {
      return this.name;

      // An dieser Stelle ist this nicht notwendig, aber zulaessig.
   }

   public int getMlichleistung()
   {
      return this.milchleistung;
   }

   public String toString()
   {
      return "Kuh[name="+ name + ",milchleistung=" + milchleistung + "]";
   }
}
