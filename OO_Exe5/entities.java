package OO_Exe5;

class ContaBancaria {
    String titular;
    double saldo;


    void depositar(double valor) {
        saldo += valor;
    }


    void sacar(double valor) {
        if (saldo >= valor) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente");}}}
