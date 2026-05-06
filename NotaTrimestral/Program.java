package NotaTrimestral;
import java.util.Scanner;
import java.util.Locale;
public class Program {
    static void main() {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Estudante estudante = new Estudante();

        System.out.print("Insira o nome do aluno: ");
        estudante.name = sc.nextLine();
        System.out.println("Insira as notas correspondentes aos trimestres: ");
        System.out.print("Primeiro trimeste: ");
        estudante.trimOne = sc.nextDouble();
        System.out.print("Segundo trimeste: ");
        estudante.trimTwo = sc.nextDouble();
        System.out.print("Terceiro trimeste: ");
        estudante.trimThree = sc.nextDouble();

        if(estudante.notaFinal() < 60){
            System.out.printf("Nota Final: %.2f%n", estudante.notaFinal() );
            System.out.println("Reprovado");
            System.out.printf("Pontos faltantes: %.2f%n" , estudante.reprovado());
        }
        else{
            System.out.println("Nota final: " + estudante.notaFinal());
            System.out.println("Aprovado");
        }
        sc.close();
    }

}
