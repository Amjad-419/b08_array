// b08_array
// d_programmstart

public class Start
{
   public static void main (String[] args)
   {
      // Beim Programmstart wird automatisch ein String-Araay 
      // args (für arguments) erzeugt.
      // Es hat so viele Elemete, wie beim Programmstart Strings 
      // uzebergeben werden. Dies koennen dann im progremm benutzt werden.

      System.out.println(args.length);

      // System.out.println(args[0]);
      // System.out.println(args[1]);

      for(int i = 0 ; i < args.length ; i++)
      {
         System.out.print(args[i]);

      }
   }
}
