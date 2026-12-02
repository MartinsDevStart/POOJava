package Encapsulamento.Exercicio02;

public class Produto {

    private String nome;
    private double preco;
    private int quantidadeEstoque;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0 || preco == 0) {
            System.out.println("Não pode ser negativa ou igual a 0!");
        }
        this.preco = preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        if (quantidadeEstoque < 0) {
            System.out.println("Não pode ser negativa!");
        }
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public void exibirInformacoes(String nome, double preco, int quantidadeEstoque) {
        System.out.println("O nome do produto: " + getNome());
        System.out.println("O preco do produto: " + getPreco());
        System.out.println("A quantidade em estoque: " + getQuantidadeEstoque());
        System.out.println("A quantidade atualizada em estoque: " + getQuantidadeEstoque());
    }

    public void aumentarEstoque(int quantidade) {
        this.quantidadeEstoque += quantidade;
    }
}
