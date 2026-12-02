package Interface.Exercicio05.Main;

import Interface.Exercicio05.ContaBancaria;
import Interface.Exercicio05.ContaCorrente;
import Interface.Exercicio05.ContaPoupanca;

public class Program {

    public static void main(String[] args) {

        ContaCorrente corrente = new ContaCorrente("Pedro", 1000.0);
        ContaPoupanca poupanca = new ContaPoupanca("Ana", 500.0);

        corrente.depositar(200.0);
        corrente.sacar(100.0);

        corrente.transferir(poupanca, 300.0);

        System.out.println("Rendimento da poupança: " + poupanca.calcularRendimento());

        System.out.println("Saldo corrente: " + corrente.getSaldo());
        System.out.println("Saldo poupança: " + poupanca.getSaldo());

        ContaBancaria[] contas = new ContaBancaria[2];
        contas[0] = corrente;
        contas[1] = poupanca;

        for (int i = 0; i < contas.length; i++) {
            contas[i].exibirTipoConta();
        }
    }
}
