package OO_Exe1;

class Lampada {


    boolean ligada = true;


    void definirEstado(int estado) {


        if (estado == 1) {
            ligada = true;


        } else if (estado == 0) {
            ligada = false;
        }


        if (ligada) {
            System.out.println("A lâmpada está acesa");
        } else {
            System.out.println("A lâmpada está apagada");
        }
    }
}
