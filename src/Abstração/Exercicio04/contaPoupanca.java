package Abstração.Exercicio04;

public class contaPoupanca extends Conta {

    public contaPoupanca(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public void calcularRendimento() {
        double valor = saldo * 0.005;
        System.out.println(valor);
    }

}
