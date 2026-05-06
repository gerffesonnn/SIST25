package OO_Exe5;

public class applications {
    static void main() {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Daniel";
        conta.saldo = 1000;


        conta.depositar(500);
        conta.sacar(300);
        conta.sacar(1500);


        System.out.println("Saldo final: " + conta.saldo);
    }

}

