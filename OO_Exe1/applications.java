package OO_Exe1;

public class applications {
    static void main() {
        Lampada lamp = new Lampada();
        lamp.ligar();


        if (lamp.ligada) {
            System.out.println("A lâmpada está acesa");
        } else {
            System.out.println("A lâmpada está apagada");
        }

    }
}
