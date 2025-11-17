// b08_array
// e_mehrdimensionales_array

public class B_DreiDimArray
{
   public static void main (String[] args)
   {
      // Zunaechst weden zwei zeieeudunebsuibake Arrays rezeugt:

      String[] zeile00 = {"000", "001", "002"};
      String[] zeile01 = {"010", "011", "012"};
      String[][] matrix0 = {zeile00,
                            zeile01 };

      String[] zeile10 = {"100", "101", "102"};
      String[] zeile11 = {"110", "111", "112"};
      String[][] matrix1 = {zeile10,
                            zeile11 };

     // Die beiden zeidimensionalen Arrays werden jetzt zu einem dreidimens....
     // Array zusammengeschoben:

      String[][][] quader = {matrix0,
                            matrix1 };

      System.out.println(quader[0][1][1]);
      System.out.println(quader[1][0][2]);
      System.out.println();

      //----------------------------------------------------------------------
      // Kurzfoum der Array-Erzeugung:

      String[][][] quader1 = { { {"000", "001", "002"},
                                 {"010", "011", "012"} },

                               { {"100", "101", "102"},
                                 {"110", "111", "112"} } };

      System.out.println(quader1[1][0][2]);
      System.out.println(quader1[0][1][1]);
      System.out.println();
     
   }
}
