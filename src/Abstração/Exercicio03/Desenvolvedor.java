package Abstração.Exercicio03;

public class Desenvolvedor extends Funcionario {

    private double bonus;

    public Desenvolvedor(String nome, double salarioBase, double bonus) {
        super(nome, salarioBase);
        this.bonus = bonus;
    }

    @Override
    public void calcularSalario(){
        double novo = salarioBase + bonus;
        System.out.println("Salario Bruto: " + novo);
    }
}