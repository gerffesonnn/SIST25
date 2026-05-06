package OO_Exe6;

class Aluno {
    String nome;
    String matricula;
    double[] notas = new double[3];


    double calcularMedia() {
        return (notas[0] + notas[1] + notas[2]) / 3;
    }


    String verificarSituacao() {
        return calcularMedia() >= 7 ? "Aprovado" : "Reprovado";
    }}

