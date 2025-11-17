// b08_array
// e_mehrdimensionales_array

public class C_Kunden_Array
{
   public static void main (String[] args)
   {
                         // Maennlich
                         //   Akadem. Gewerbl. Selbst.
      int [][][] umstaz = { { {2000,  1000,    4000},     // Nord
                              { 800,  500,     2000} },   // Sued
                     
                         // Weiblich
                         //   Akadem. Gewerbl. Selbst.
                            { {3000,  2000,    2500},     // Nord
                              {1000,  900 ,    1500} } }; // Sued

      final int MAENNLICH  = 0;  // final kennzeichnet eine Konsatnte.
      final int WEIBLICH   = 1;
      final int NORD       = 0;
      final int SUED       = 1;
      final int AKADEM     = 0;
      final int GEWERB     = 1;
      final int SELBST     = 2;

      System.out.println(umstaz[WEIBLICH][NORD][SELBST]);
      System.out.println(umstaz[MAENNLICH][SUED][GEWERB]);
      System.out.println();

      // Ausgabe aller Umsaetze:
 
      for(int geschlecht = MAENNLICH; geschlecht <= WEIBLICH; geschlecht++)
      {
         for(int region = NORD ;region <= SUED; region++)
         {
            for(int beruf = AKADEM; beruf <= SELBST; beruf++)
            {
                  System.out.println(umstaz[geschlecht][region][beruf]);
            }
         }
      }
      System.out.println();

      // Gesatmtumsatz aller gewerblich berufstartigen Kunden:

      int gesamt = 0;

      for(int geschlecht = MAENNLICH; geschlecht <= WEIBLICH; geschlecht++)
      {
         for(int region = NORD ;region <= SUED; region++)
         {
            for(int beruf = AKADEM; beruf <= SELBST; beruf++)
            {
               if(beruf == GEWERB)
               {
                  gesamt += umstaz[geschlecht][region][beruf];
               }
            }
         }
      }
      System.out.println(gesamt);
      System.out.println();

      // Gesatmtumsatz aller Kunden im Sueden:

      gesamt = 0;

      for(int geschlecht = MAENNLICH; geschlecht <= WEIBLICH; geschlecht++)
      {
         for(int region = NORD ;region <= SUED; region++)
         {
            for(int beruf = AKADEM; beruf <= SELBST; beruf++)
            {
               if(region == SUED)
               {
                  gesamt += umstaz[geschlecht][region][beruf];
               }
            }
         }
      }
      System.out.println(gesamt);
      System.out.println();

      // Gesatmtumsatz aller Akademker:innen im Norden:

      gesamt = 0;

      for(int geschlecht = MAENNLICH; geschlecht <= WEIBLICH; geschlecht++)
      {
         for(int region = NORD ;region <= SUED; region++)
         {
            for(int beruf = AKADEM; beruf <= SELBST; beruf++)
            {
               if(region == NORD && beruf == AKADEM)
               {
                  gesamt += umstaz[geschlecht][region][beruf];
               }
            }
         }
      }
      System.out.println(gesamt);
      System.out.println();
   }
}
