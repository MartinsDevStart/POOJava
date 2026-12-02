package Abstração.Exercicio05;

public class pagamentoCartao extends Pagamento {

    private int numeroParcelas;

    public pagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento com Cartão  ");
        System.out.println("Valor: " + valor);
        System.out.println("Parcelas: " + numeroParcelas);
    }
}
