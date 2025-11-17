// b08_array
// b_array_und_for

public class Feld3
{
   public static void main (String[] args)
   {
      String textArray[] = new String[6];

      textArray[0] = "Guten";
      textArray[1] = "Morgen";
      textArray[2] = "Hamburg";
      textArray[3] = "Die";
      textArray[4] = "Sonne";
      textArray[5] = "lacht!";

      // sehr oft wird ein Array in einer Scleife benutzt. Das Duechlaufen durch ein Array
      // wird als iteration bezeichnet. 

      for(int i = 0 ; i < textArray.length ; i++)
      {
         System.out.print(textArray[i] + " ");

      }
      System.out.println();

      // Jedes Array hat das Attribut length. Dieses 
      // Attribut enthaelt die Information ueber die
      // laenge des Arrays. Dieses Attribut kann sehr
      // gut als Endwert in einer for-Schleife benutzt werden.
   }
}
