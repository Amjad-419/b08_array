// b08_array
// e_mehrdimensionales_array

public class A_ZwieDimArray
{
   public static void main (String[] args)
   {
      // Zeẃi gleichartige eindimensionsle Arrays werden erzeugt:

      //                 spalte0 spalte1   spalte2
      String[] zeile0 = {"Alex", "Bernd", "Claus"};
      String[] zeile1 = {"Anna", "Berta", "Clara"};

      // Die beiden eindimensionalen Arrays sind Objekete.
      // Die werden jetzt in ein weiteres Array aufgenommen.
      // Dadurch entsteht ein zweidim..... Array:
      
      String[][] matrix0 = {zeile0,
                            zeile1 };

      System.out.println(matrix0[0][2]);
      System.out.println(matrix0[1][0]);
      System.out.println();

      // -----------------------------------------------------------------
      // Nun wird ein weiteres gleichartiges zweidimensionales Array erzeugt:

      //                    spalte0   spalte1  spalte2
      String[][] matrix1 = {{"Tick", "Trick", "track"},   // zeile0
                           {"Tinki", "Winki", "Lala"} };   // zeile1

      System.out.println(matrix1[0][2]);
      System.out.println(matrix1[1][0]);
      System.out.println();

      // ----------------------------------------------------------------
      // die aeussere Schleife iteriert durch die Zeilen der Matrix.

      for(int zeile = 0; zeile < matrix1.length; zeile++)
      {
         // Die innere Schlefe iteriert durch die Spalten der jewils aktuellen Zeile:
         for(int spalte = 0; spalte < matrix1[zeile].length; spalte++)
         {
            System.out.println(matrix1[zeile][spalte]);
         }
      }
      System.out.println();
   }
}
