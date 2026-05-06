package OO_Exe9;

class Contato {
    String nome;
    String telefone;
}


    class Agenda {
        Contato[] contatos = new Contato[5];


        void listarNomes() {
            for (int i = 0; i < contatos.length; i++) {
                if (contatos[i] != null) {
                    System.out.println(contatos[i].nome);

                }
            }
        }
}