package OO_Exe9;

public class applications {
    static void main() {
        Agenda agenda = new Agenda();


        agenda.contatos[0] = new Contato();
        agenda.contatos[0].nome = "Ana";


        agenda.contatos[1] = new Contato();
        agenda.contatos[1].nome = "Carlos";


        agenda.listarNomes();

    }
}
