  /*
  Ashley Palmer
   June 2025
   Chapter 3
*/
import java.util.*;
public class MagicDates{
   static Scanner scanner = new Scanner (System.in);
   public static void main(String[] args){
      //declare variables
      System.out.print("Enter the month: ");
      int month = scanner.nextInt();
      System.out.print("Enter the date: ");
      int date = scanner.nextInt();
      System.out.print("Enter the year: ");
      int year = scanner.nextInt();
      //magic if year = month * date
      int test = month * date;
      if(test == year)
         System.out.print("The date is magic");
      else
         System.out.print("The date is not magic");
      scanner.close();
   }
}