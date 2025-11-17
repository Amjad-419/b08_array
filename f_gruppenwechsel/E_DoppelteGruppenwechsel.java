// b08_array
// f_gruppenwechsel

public class E_DoppelteGruppenwechsel
{
   public static void main(String[] args)
   {
      // Dies ist eine Loesunfng mit geschachtelten Schleifen. 
      // Bei dieser Loesung ist wider eine eingene Variable 
      // fuer dis aktuelle Rechnungsnemmer notwendig.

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
      
      // Fuer jeden Kundenb als aeusseren Gruppenkopf die Kundennummer, 
      //    fuer jede Rechnung des Kunden als inneren Gruppenkopf die 
      //    Renhnungsnummer und das Datum,
      //      dann fuer jede Rechnungspsition der Rechnung die 
      //      positionsnummer und den Betrag,
      //    anschliessend als innneren Gruppenfuss fuer die Rechnnung 
      //    den Gesamtrehnungsbetrag,
      // und absxhliessund als arusseren Gruppenfuss fuer den Kunden 
      // seinen Gesamtumsatz ausgeben:

      int rechnungsbtrag = 0;
      int i              = 0;
      int rechnungsNr    = 0;
      int kundenNr       = 0;
      int kundenumsatz   = 0;

      while(i < rechnung.length)
      {
         // Aeusserer Gruppenkopf (Kunde).
         // ("Blich zureck " zur letztten KundenNR)
         System.out.println("Kunde " + rechnung[i][0]);
         kundenNr = rechnung[i][0];
         kundenumsatz = 0;

         while(i < rechnung.length && rechnung[i][0 ] == kundenNr )
         {

		      // Innerer Gruppenkopf (Rechnung).
		      System.out.println("ReNr " + rechnung[i][1] 
		                         + " vom " + rechnung[i][5]
		                         + ". " + rechnung[i][4] 
		                         + ". " + rechnung[i][3]);

		      rechnungsNr = rechnung[i][1];
		      rechnungsbtrag = 0;

		      // Guppenrumpf (wird fuer jeden Datensatz ausgefuehrt).
		      // Innerhalb dieseer Schleife wird Nicht beu jedem Datensatz gepruft,
		      // ob ein kopf oder Fuss ausgegben werden soll.
		      while(i < rechnung.length && rechnung[i][1 ] == rechnungsNr)
		      {
		         rechnungsbtrag +=  rechnung[i][6];
		         System.out.println(rechnung[i][2] + " " +
		                            rechnung[i][6] + " Euro"); 
		         i++;
		      }

		      // Innerer Gruppenfuss (Rechnung).
		      System.out.println("Rechnungsbtrag: " + rechnungsbtrag + " Euro");
		      System.out.println();
            kundenumsatz += rechnungsbtrag;
         }

         // Auesserer Gruppenfuss (Kunde).
         System.out.println("Kundeumsatz:    " + kundenumsatz);
         System.out.println("----------------------------");
         System.out.println();

      }
   }
}
