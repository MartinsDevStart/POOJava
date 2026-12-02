package Polimorfismo.Exercicio02.MaIn;

import Polimorfismo.Exercicio02.Desenvolvedor;
import Polimorfismo.Exercicio02.Funcionarios;
import Polimorfismo.Exercicio02.Gerente;

public class Program {

    static void main(String[] args) {

        Funcionarios desenvolvedor = new Desenvolvedor();
        Funcionarios gerente = new Gerente();

        desenvolvedor.calcularSalario();
        System.out.println();
        gerente.calcularSalario();

    }
}
