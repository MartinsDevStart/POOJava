package Herança.Exercicio05;

public class Designer extends Funcionario{

    private String ferramentaPrincipal;

    public Designer(String nome, double salarioBase, String ferramentaPrincipal) {
        super(nome, salarioBase);
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.ferramentaPrincipal = ferramentaPrincipal;
    }

    @Override
    public void calcularSalario() {
        System.out.println(salarioBase * 1.10);
    }

    public void exibirDesigner() {
        System.out.println("Nome: " + nome);
        System.out.println("Salario Base: " + salarioBase);
        System.out.println("Ferramenta Principal: " + ferramentaPrincipal);
        calcularSalario();
    }
}
