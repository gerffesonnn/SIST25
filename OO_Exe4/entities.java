package OO_Exe4;

class Produto {
    String nome;
    double preco;
    int quantidadeEstoque;


    void exibirResumo() {
        double total = preco * quantidadeEstoque;
        System.out.println("Produto: " + nome);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidadeEstoque);
        System.out.println("Valor total em estoque: " + total);
    }}

