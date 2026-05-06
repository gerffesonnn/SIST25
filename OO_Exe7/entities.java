package OO_Exe7;

class Carro {
    String modelo;
    String marca;
    double velocidadeAtual;


    void acelerar() {
        velocidadeAtual += 10;
        System.out.println("Velocidade: " + velocidadeAtual + " km/h");
    }


    void frear() {
        velocidadeAtual -= 10;
        if (velocidadeAtual < 0) velocidadeAtual = 0;
        System.out.println("Velocidade: " + velocidadeAtual + " km/h");
    }
}
