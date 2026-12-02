package Herança.Exercicio04;

public class Gato extends Animal{

    private String cor;

    public Gato(String nome, int idade, String cor) {
        super(nome, idade);
        this.cor = cor;
    }

    public void exibirGato() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Cor: " + cor);
    }
}
