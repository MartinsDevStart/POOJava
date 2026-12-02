package Abstração.Exercicio03.Main;

import Abstração.Exercicio03.Desenvolvedor;
import Abstração.Exercicio03.Gerente;

public class Program {

    public static void main(String[] args) {

        Desenvolvedor desenvolvedor = new Desenvolvedor("Pedro", 2600.0, 1173.0);
        Gerente gerente = new Gerente("Gerente do itau", 12000.0, 3000.0);

        desenvolvedor.exibirDados();
        desenvolvedor.calcularSalario();

        System.out.println();

        gerente.exibirDados();
        gerente.calcularSalario();
    }
}
