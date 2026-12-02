package Interface.Exercicio03;

import Interface.Exercicio03.Interface.Pagamento;

public class PagamentoBoleto implements Pagamento {

    @Override
    public double calcularValorFinal(double valor) {
        return valor;
    }

}
