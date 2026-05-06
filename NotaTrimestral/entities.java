package NotaTrimestral;

class Estudante {
    public String name;
    public double trimOne;
    public double trimTwo;
    public double trimThree;


    public double notaMinima = 60;

    public double notaFinal(){

        return trimOne + trimTwo + trimThree;
    }
    public double reprovado(){

        return notaMinima - notaFinal();
    }
}

