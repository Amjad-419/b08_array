// b08_array
// a_int_array

public class Feld
{
   public static void main (String[] args)
   {
      int zahl[];                   // Dejkaration einer Variablen vom Typ int[] , lso einer Variablen
                                    // fuer ine int-Array.

      zahl = new int[6];            // Das Array wird erzeugt.
                                    // Das Array ist ein Pgjekt.
                                    // Die groesse des Arrays muss an dieser Stelle endgueltig festgelegt werden.
      
      zahl[0] = 4711;               // Dem ersten Element des Arrays wird die Zahl 4711 zugewiesesn.

      zahl[3] = 42;                 // Dem vierten Element des Arrays wird die Zahl 42 zugewiesesn.

      System.out.println(zahl[0]);

      System.out.println(zahl[1]);  // .. ist mit 0 vobelegt.

      System.out.println(zahl[3]);

      zahl[5] = zahl[3] +zahl[0];   // Mann kann auch rechnenn.
      System.out.println(zahl[5]);

      System.out.println(zahl[6]);  // 

      // ....Loestt eine  ArrayIndexOutOfBoundsException aus.
      // Ein Element Nr, 6 gebt es nicht.
      // Die hoechste Positions-Nummer ist 5.
   }
}
