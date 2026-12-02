package Interface.Exercicio05;

import Interface.Exercicio05.Interfaces.Transferencia;

public class ContaCorrente extends ContaBancaria implements Transferencia {

    public ContaCorrente(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public void exibirTipoConta() {
        System.out.println("Conta Corrente");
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
