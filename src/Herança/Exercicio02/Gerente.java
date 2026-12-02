package Herança.Exercicio02;

public class Gerente extends Funcionario {

    private String departamentos;
    private double bonus;

    public String getDepartamentos() {
        return departamentos;
    }

    public void setDepartamentos(String departamentos) {
        this.departamentos = departamentos;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public void calcularSalarioTotal() {
        System.out.println("Nome: " + getNome());
        System.out.println("Salario: " + getSalario());
        System.out.println("Departamento: " + getDepartamentos());
        System.out.println("Bonus: " + getBonus());
        this.salario += bonus;
        System.out.println("Novo salario: " + getSalario());
    }
}
