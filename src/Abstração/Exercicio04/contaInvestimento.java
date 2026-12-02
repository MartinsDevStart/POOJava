package Abstração.Exercicio04;

public class contaInvestimento extends Conta {

    public contaInvestimento(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public void calcularRendimento() {
        double valor = saldo * 0.01;
        System.out.println(valor);
    }
}
