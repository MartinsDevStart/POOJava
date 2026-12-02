package Herança.Exercicio02.Main;

import Herança.Exercicio02.Funcionario;
import Herança.Exercicio02.Gerente;

public class Program {

    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario();
        Gerente gerente = new Gerente();

        funcionario.setNome("Pedro");
        funcionario.setSalario(2600.0);

        gerente.setNome("Dono do Itau");
        gerente.setSalario(30000.0);
        gerente.setDepartamentos("TI");
        gerente.setBonus(5000.0);

        funcionario.exibirInformacoes();

        System.out.println();

        gerente.calcularSalarioTotal();
    }
}
