package Abstração.Exercicio04.Main;

import Abstração.Exercicio04.contaInvestimento;
import Abstração.Exercicio04.contaPoupanca;

public class Program {

    public static void main(String[] args) {

        contaPoupanca poupanca = new contaPoupanca("Breno", 10000.0);
        contaInvestimento investimento = new contaInvestimento("Thomaz", 5000.0);

        poupanca.depositar(500);
        System.out.println(poupanca.getSaldo());
        poupanca.calcularRendimento();

        System.out.println();

        investimento.depositar(200);
        System.out.println(investimento.getSaldo());
        investimento.calcularRendimento();
    }
}
