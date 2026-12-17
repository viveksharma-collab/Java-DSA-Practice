import java.util.Scanner;
public class main
  {
    public static void main(String [] args){
    Scanner sc = new Scanner ( System.in);
    
      int n;
      int rev = 0;
      System.out.println("Enter number");
      n = sc.nextInt();
      int orignal =n;
      while(num>0)
        {
          int rem = n % 10;
          rev = rev * 10 + rem;
          n = n/10;
        }
      if ( orignal == rev)
      {
        System.out.println("palindrome");
      }
      else
      {
        System.out.println("not");
      }
    }
  }
      
