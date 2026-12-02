package Herança.Exercicio05;

public class Desenvolvedor extends Funcionario{

    private String linguagemPrincipal;

    public Desenvolvedor(String nome, double salarioBase, String linguagemPrincipal) {
        super(nome, salarioBase);
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.linguagemPrincipal = linguagemPrincipal;
    }

    @Override
    public void calcularSalario() {
        System.out.println(salarioBase * 1.15);
    }

    public void exibirDesenvolvedor() {
        System.out.println("Nome: " + nome);
        System.out.println("Salario Base: " + salarioBase);
        System.out.println("Linguagem Principal: " + linguagemPrincipal);
        calcularSalario();
    }
}
