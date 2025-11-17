// b08_array
// f_gruppenwechsel

public class A_EinfacherGruppenwechsel
{
   public static void main(String[] args)
   {
      // Zweidimensionales Array mit Rechnungen fuer Kunden.
      
      //                   KdNr  ReNr Pos Jahr Mon Tag Preis
      int[][] rechnung = {{1426, 1000, 1, 2017, 9,  2,  200},
                          {1426, 1000, 2, 2017, 9,  2,  500},
                          {1426, 1000, 3, 2017, 9,  2,  100},
                          
                          {1426, 1001, 1, 2017, 9,  3,  100},
                          {1426, 1001, 2, 2017, 9,  3,  200},
                          {1426, 1001, 3, 2017, 9,  3,  100},
                          {1426, 1001, 4, 2017, 9,  3,  300},
                          
                          {1426, 1002, 1, 2017, 9,  7,  500},
                          {1426, 1002, 2, 2017, 9,  7,  100},
                          
                          {9104, 1003, 1, 2017, 9,  7,  200},
                          {9104, 1003, 2, 2017, 9,  7,  100},
                          {9104, 1003, 3, 2017, 9,  7,  300},
                          {9104, 1003, 4, 2017, 9,  7,  100},
                          {9104, 1003, 5, 2017, 9,  7,  200},
                          
                          {9104, 1004, 1, 2017, 9,  9,  300},
                          {9104, 1004, 2, 2017, 9,  9,  100} };
      
      // Fuer alle Rechnungs-Positionen die Rechnungs-Nr, die
      // Rechnungs-Positions-Nr und den Preis ausgeben:
 
       for(int i = 0 ; i < rechnung.length; i++)
      {
         System.out.println(rechnung[i][1] + " " +
                            rechnung[i][2] + " " +
                            rechnung[i][6]); 
      }

      System.out.println("***************");

      // ... zusartzlich fuer jede Rechunug als Gruppenkopf die Rechnungs-Nr und das Datum ausgeben:
      int rechnungsNr = 0;

      for(int i = 0 ; i < rechnung.length; i++)
      {
         if(rechnungsNr != rechnung[i][1])
         {
            System.out.println(rechnung[i][1] + "   " + rechnung[i][5]
                                              + ". " + rechnung[i][4] 
                                              + ". " + rechnung[i][3]);
            rechnungsNr = rechnung[i][1];
         }
         System.out.println(rechnung[i][1] + " " +
                            rechnung[i][2] + " " +
                            rechnung[i][6]); 
      }

      System.out.println("***************");

      // ....zusartzlich fuer jede Rechunug als Gruppenfuss die Gesatmt-Rechnung:

      rechnungsNr = 0;
      int rechnungsbtrag = 0;

      for(int i = 0 ; i < rechnung.length; i++)
      {
         // Gruppenkopf ("Blick zureck") zur letzten RechnungsNr.
         if(rechnungsNr != rechnung[i][1])
         {
            System.out.println("ReNr " + rechnung[i][1] 
                               + "   " + rechnung[i][5]
                               + ". " + rechnung[i][4] 
                               + ". " + rechnung[i][3]);
            rechnungsNr = rechnung[i][1];
            rechnungsbtrag = 0;
         }

         // Guppenrumpf /(wird fuer jeden Datensatz ausgefuehrt)
         rechnungsbtrag += rechnung[i][6];
         System.out.println(rechnung[i][2] + " " +
                            rechnung[i][6] + "Euro"); 

         // Gruppenfuss (" Blick nach vorn" zumnaechsten RechnungsNr)
         // Sonderfall letzter Datensatz (Short circuit evaluation bei "oder")
         if(i == rechnung.length - 1 || rechnungsNr != rechnung[i+1][1])
         {  
            System.out.println("Rechnungsbtrag: " + rechnungsbtrag + "Euro");
            System.out.println();
         }
      }
   }
}
