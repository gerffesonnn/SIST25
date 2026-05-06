package OO_Exe6;

public class applications {
    static void main() {
        Aluno a = new Aluno();
        a.nome = "Daniel";
        a.matricula = "123";
        a.notas[0] = 7;
        a.notas[1] = 8;
        a.notas[2] = 6;


        System.out.println("Média: " + a.calcularMedia());
        System.out.println("Situação: " + a.verificarSituacao());
    }

}

