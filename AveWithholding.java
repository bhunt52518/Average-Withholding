import java.util.Scanner;

public class AveWithholding {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      double weeklyWage;
      double taxHold;

      System.out.println("Enter your weekly wage without symbols (ie. 3458): ");
      weeklyWage = scnr.nextDouble(); 

      if (weeklyWage <= 0) {
         System.out.println("Invalid entry. Wage can't be less than or equal to 0");
         return;
      }

      System.out.println("You entered: " + weeklyWage);
      
      double totalTax = 0.0 ;
      double taxableWage = weeklyWage;
      

      if (taxableWage > 499) {
         totalTax += 499 * 0.10;
         taxableWage -= 499;
      } else {
         totalTax += taxableWage * 0.10;
         taxableWage = 0;
      }

      if (taxableWage > 1000) {
         totalTax += 1000 * 0.15;
         taxableWage -= 1000;
      } else if (taxableWage > 0) {
         totalTax += taxableWage * 0.15;
         taxableWage = 0;
      }
 
      if (taxableWage > 1000) {
         totalTax += 1000 * 0.20;
         taxableWage -= 1000;
      } else if (taxableWage > 0) {
         totalTax += taxableWage * 0.20;
         taxableWage = 0;
      }

      if (taxableWage > 1000) {
         totalTax += 1000 * 0.30;
      }

      System.out.println("Your weekly withholding is: $" + totalTax);
   }
}

