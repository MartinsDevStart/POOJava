package Interface.Exercicio05;

public abstract class ContaBancaria {

    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if(valor <= 0) {
            System.out.println("Não pode depositar um valor negativo ou igual a zero!");
        }
    }

    public void sacar(double valor) {
        if(valor > 0 && valor <= saldo) {
            System.out.println("Não é permitido saque com saldo maior que o do deposito!");
        }
    }

    public abstract void exibirTipoConta();
}
