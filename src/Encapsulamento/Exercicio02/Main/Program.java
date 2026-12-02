package Encapsulamento.Exercicio02.Main;

import Encapsulamento.Exercicio02.Produto;

public class Program {

    public static void main(String[] args) {

        Produto produto = new Produto();

        produto.setNome("Notebook Gamer");
        produto.setPreco(4.500);
        produto.setQuantidadeEstoque(20);

        produto.aumentarEstoque(5);

        produto.exibirInformacoes(produto.getNome(), produto.getPreco(), produto.getQuantidadeEstoque());



    }
}
