// b08_array
// a_int_array

public class Feld2
{
   public static void main (String[] args)
   {
      // Die Deklaration und die Erzeugung eines Arrays und die Initialisierung der Array-Elemente
      // koennen auch in Eineer Zeile erfolgen:
      int zahl[] = {4711, 0 ,0 ,42, 0, 0};

      System.out.println(zahl[0]);
      System.out.println(zahl[1]);
      System.out.println(zahl[2]);
      System.out.println(zahl[3]);
      System.out.println(zahl[4]);
      System.out.println(zahl[5]);

      zahl [5] = zahl[0] + zahl [3];

      System.out.println(zahl[0]);
      System.out.println(zahl[5]);
   }   
}
