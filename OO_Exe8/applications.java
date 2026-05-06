package OO_Exe8;

public class applications {
    static void main() {
        Funcionario f = new Funcionario();
        f.nome = "Daniel";
        f.sobrenome = "Silva";
        f.salarioMensal = 2000;


        f.darAumento(10);


        System.out.println("Salário anual: " + f.salarioAnual());
    }
}