// b08_array
// f_gruppenwechsel

public class F_DoppelteGruppenwechsel
{
   public static void main(String[] args)
   {
      // Bei dieser Loesung wird darauf verzichtet, die jeweils 
      // aktuelle Rechnungsnummer in einer eigenen Variablen zu speichern.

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
      
      // Ein Lidtenkopf als uebersxhrift,
      //    fuer jeden Kundenb als aeusseren Gruppenkopf die Kundennummer, 
      //       fuer jede Rechnung des Kunden als inneren Gruppenkopf die 
      //       Renhnungsnummer und das Datum,
      //          dann fuer jede Rechnungspsition der Rechnung die 
      //          positionsnummer und den Betrag,
      //       anschliessend als innneren Gruppenfuss fuer die Rechnnung 
      //       den Gesamtrehnungsbetrag,
      //    als auesseren Gruppenfuss fuer den Kuden seinen Kundenumsatz
      // und abschliessund als Listenfuss den Gruppenfuss den Gesamtumsatz
      // ausgeben:

      // ausugeben
 
      int rechnungsbtrag = 0;
      int kundenumsatz   = 0;
      int gesamtumsatz   = 0;

      // listenkopf
      System.out.println("Rechnungen aller Kunden");
      System.out.println("========================");
      System.out.println();

      for(int i = 0 ; i < rechnung.length; i++)
      {
         // Aeusserer Gruppenkopf 
         // ("Blich zureck " zur letztten KundenNR)
         if(i == 0  || rechnung[i][0] != rechnung[i-1][0])
         {
            System.out.println("kunde    " + rechnung[i][0]);
            kundenumsatz = 0;
         }

         // Innnerer  Gruppenkopf ("Blick zureck") zur letzten RechnungsNr.
         if(i == 0 || rechnung[i-1][1] != rechnung[i][1])
         {
            System.out.println("ReNr " + rechnung[i][1] 
                               + "   " + rechnung[i][5]
                               + ". " + rechnung[i][4] 
                               + ". " + rechnung[i][3]);
         }

         // Guppenrumpf /(wird fuer jeden Datensatz ausgefuehrt)
         rechnungsbtrag += rechnung[i][6];
         System.out.println(rechnung[i][2] + " " +
                            rechnung[i][6] + " Euro"); 
         
         // Innerer Gruppenfuss (" Blick nach vorn" zumnaechsten RechnungsNr)
         if(i == rechnung.length - 1 || rechnung[i][1] != rechnung[i+1][1])
         {  
            System.out.println("Rechnungsbtrag " + rechnungsbtrag + " Euro");
            System.out.println();
            kundenumsatz += rechnungsbtrag;
            rechnungsbtrag = 0;
         }

         // Auesserer Gruppenfuss
         // ("Blick nach vorne" zur naschstem KundeerNr)
         if(i == rechnung.length - 1  || rechnung[i][0] != rechnung[i+1][0])
         {
            System.out.println("Kundenumsatz   " + kundenumsatz + " Euro");
            System.out.println("-------------------------");
            System.out.println();
            gesamtumsatz += kundenumsatz; 
         }
      }
      // Listenfuss
      System.out.println("Gesatmumsatz:  " + gesamtumsatz + " Euro");
      System.out.println("=========================");
      System.out.println();
   }
}
