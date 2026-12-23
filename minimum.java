public class Main
  {
    public static void main (String [] args )
    {
      int [] arr = { 1, 23, 4, 5, 6, 9 };
      int min = arr[0];
      for ( int i = 1; i < arr.length; i++)
        {
          if ( arr[i] < min )
          {
            min = arr[i];
          }
        }
      System.out.println(min);
    }
  }
