// b08_array
// c_objekt_array

public class Bauernhof
{
   public static void main (String[] args)
   {
      Kuh stall[] = new Kuh[10];
      
      // Statt in einzelenen Variablen werden die 
      // Kun-Objekt jetzt in Array-Elementen
      // untergebracht:

      stall[0] = new Kuh("Lisa");
      stall[4] = new Kuh("Milka");

      stall[0].setMlichleistung(25);
      stall[4].setMlichleistung(21);

      System.out.println(stall[0]);
      System.out.println(stall[4]);
   }
}
