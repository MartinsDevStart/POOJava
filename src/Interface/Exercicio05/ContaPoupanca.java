package Interface.Exercicio05;

import Interface.Exercicio05.Interfaces.Investimento;
import Interface.Exercicio05.Interfaces.Transferencia;

public class ContaPoupanca extends ContaBancaria implements Transferencia, Investimento {

    public ContaPoupanca(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public void exibirTipoConta() {
        System.out.println("Conta Poupanca");
    }

    @Override
    public double calcularRendimento() {
        return getSaldo() * 0.005;
    }

    @Override
    public void transferir(ContaBancaria destino, double valor) {
        if (valor > 0 && valor <= getSaldo()) {
            sacar(valor);
            destino.depositar(valor);
            System.out.println("Transferência de R$ " + valor + " realizada para " + destino.getTitular());
        } else {
            System.out.println("Transferência inválida.");
        }
    }

}
