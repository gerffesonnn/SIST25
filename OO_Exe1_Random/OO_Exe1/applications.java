package OO_Exe1;
import java.util.Random;
public class applications {
    static void main() {
        Lampada lamp = new Lampada();
        Random random = new Random();

        int na = random.nextInt(2);
        lamp.definirEstado(na);
    }
}
