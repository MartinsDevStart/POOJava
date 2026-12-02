package Interface.Exercicio03;

import Interface.Exercicio03.Interface.Pagamento;

public class PagamentoCartao implements Pagamento {

    @Override
    public double calcularValorFinal(double valor) {
        return valor * 1.03;
    }

}
