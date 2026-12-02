package Interface.Exercicio03;

import Interface.Exercicio03.Interface.Pagamento;

public class PagamentoPix implements Pagamento {

    @Override
    public double calcularValorFinal(double valor) {
        return valor * 0.95;
    }

}
