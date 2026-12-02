package Abstração.Exercicio05;

public class pagamentoBoleto extends Pagamento {

    private String dataVencimento;

    public pagamentoBoleto(double valor, String dataVencimento) {
        super(valor);
        this.dataVencimento = dataVencimento;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento com Boleto");
        System.out.println("Valor: " + valor);
        System.out.println("Data de Vencimento: " + dataVencimento);
    }
}
