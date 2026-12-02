package Encapsulamento.Exercicio01;

public class Pessoa {

    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade < 0 ) {
            System.out.println("Idade não pode ser negativa!");
        }
        this.idade = idade;
    }

    public void apresentar(String nome, int idade) {
        System.out.println("Seu nome é: " + getNome());
        System.out.println("Sua idade é: " + getIdade());


    }
}
