package Triangulo;
import java.util.Locale;
import java.util.Scanner;

public class Applications {
    static void main() {
        Locale.setDefault(Locale.US);

        Scanner sc = new Scanner(System.in);

        Triangle x, y;//Tipo de Objeto criado pexpecificamente para este calculo

        x = new Triangle();//Valores que serao inseridos dentro das variaveis
        y = new Triangle();//Valores que serao inseridos dentro das variaveis

        System.out.println("Enter the measures of triangle X: ");
        x.a = sc.nextDouble();//aqui valores digitados sendo levados para dentro do objeto
        x.b = sc.nextDouble();
        x.c = sc.nextDouble();
        System.out.println("Enter the measures of triangle x: ");
        y.a = sc.nextDouble();//aqui valores digitados sendo levados para dentro do objeto
        y.b = sc.nextDouble();
        y.c = sc.nextDouble();

        double areaX = x.area();//a variavel x contem os valores que foram digitados e teram seus valores calculados pe-
        //funcao .area que criamos nao precisando digitar as formulas aqui.
        double areaY = y.area();


        System.out.println("Triangle X area: " + areaX);
        System.out.println("Triangle Y area: " + areaY);


        if(areaX > areaY){
            System.out.println("Larger area: X");
        }else {
            System.out.println("Larger area: Y");
        }
        sc.close();

    }
}
