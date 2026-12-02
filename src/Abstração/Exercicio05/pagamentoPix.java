package Abstração.Exercicio05;

public class pagamentoPix extends Pagamento {

    public pagamentoPix(double valor) {
        super(valor);
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via Pix");
    }
}
