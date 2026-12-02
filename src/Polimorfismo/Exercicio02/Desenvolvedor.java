package Polimorfismo.Exercicio02;

public class Desenvolvedor extends Funcionarios{

    private double bonus;

    @Override
    public double calcularSalario() {
        return salarioBase + bonus;
    }

}
