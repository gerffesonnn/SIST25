package OO_Exe8;

class Funcionario {
    String nome;
    String sobrenome;
    double salarioMensal;


    void darAumento(double porcentagem) {
        salarioMensal += salarioMensal * (porcentagem / 100);
    }


    double salarioAnual() {
        return salarioMensal * 12;
    }
}