package Abstração.Exercicio03;

public class Gerente extends Funcionario {

    private double comissao;

    public Gerente(String nome, double salarioBase, double comissao) {
        super(nome, salarioBase);
        this.comissao = comissao;
    }

    @Override
    public void calcularSalario(){
        double novo = salarioBase + comissao;
        System.out.println("Salario Bruto: " + novo);
    }
}
