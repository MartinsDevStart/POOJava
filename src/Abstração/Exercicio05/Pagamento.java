package Abstração.Exercicio05;

public abstract class Pagamento {

    protected double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void exibirValor() {
        System.out.println("Valor: " + valor);
    }

    public abstract void processarPagamento();

}
