package OO_Exe10;

public class applications {
    static void main() {
        Termometro t = new Termometro();
        t.celsius = 25;


        System.out.println("F: " + t.paraFahrenheit());
        System.out.println("K: " + t.paraKelvin());

    }
}
