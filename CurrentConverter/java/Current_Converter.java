package CurrentConverter.java;

import java.util.Locale;
import java.util.Scanner;
 public class Current_Converter {
   public static void main() {

                Locale.setDefault(Locale.US);
                Scanner sc = new Scanner(System.in);

                System.out.print("What is the dollar price? ");
                double price  = sc.nextDouble();
                System.out.print("How many dollars will be bought? ");
                double manyDollars = sc.nextDouble();
                double result = CurrentConverter.reaisAmount(price,manyDollars);
                System.out.printf("Amount to be paid in reais: %.2f%n" , result);
                sc.close();
            }

     }


