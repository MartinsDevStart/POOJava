package Interface.Exercicio03.Main;

import Interface.Exercicio03.Interface.Pagamento;
import Interface.Exercicio03.PagamentoBoleto;
import Interface.Exercicio03.PagamentoCartao;
import Interface.Exercicio03.PagamentoPix;

public class Program {

    public static void main(String[] args) {

        Pagamento pix = new PagamentoPix();
        Pagamento cartao = new PagamentoCartao();
        Pagamento boleto = new PagamentoBoleto();


        System.out.println("Pix: " + pix.calcularValorFinal(1000.0));
        System.out.println("Cartao: " + cartao.calcularValorFinal(1000.0));
        System.out.println("Boleto: " + boleto.calcularValorFinal(1000.0));
    }
}
