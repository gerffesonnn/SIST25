package OO_Exe2;

public class applications {
    static void main() {
         {


            Cachorro c1 = new Cachorro();
            c1.nome = "Rex";
            c1.raca = "Labrador";
            c1.idade = 3;


            Cachorro c2 = new Cachorro();
            c2.nome = "Bob";
            c2.raca = "Poodle";
            c2.idade = 2;


            c1.latir();
            c2.latir();
        }

    }
}
