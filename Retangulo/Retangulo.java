package Retangulo;
import java.util.Scanner;
import java.util.Locale;

public class Retangulo {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        values valores = new values();
        System.out.println("Enter rectangle width and height: ");
        valores.altura = sc.nextDouble();
        valores.largura = sc.nextDouble();

        System.out.printf("Area: %.2f%n", valores.area() );
        System.out.printf("Perimetro: %.2f%n", valores.perimetro());
        System.out.printf("Diagonal: %.2f%n", valores.diagonal());
        sc.close();
    }

}
