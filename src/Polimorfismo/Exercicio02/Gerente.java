package Polimorfismo.Exercicio02;

public class Gerente extends Funcionarios {

    private double comissao;

    @Override
    public double calcularSalario() {
        return salarioBase + comissao;
    }
}
