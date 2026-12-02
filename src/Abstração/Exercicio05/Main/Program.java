package Abstração.Exercicio05.Main;

import Abstração.Exercicio05.pagamentoBoleto;
import Abstração.Exercicio05.pagamentoCartao;
import Abstração.Exercicio05.pagamentoPix;

public class Program {

    public static void main(String[] args) {

        pagamentoPix pix = new pagamentoPix(3000.0);
        pagamentoCartao cartao = new pagamentoCartao(1000.0, 3);
        pagamentoBoleto boleto = new pagamentoBoleto(2000.0, "10/05/2027");

        pix.processarPagamento();
        System.out.println();
        cartao.processarPagamento();
        System.out.println();
        boleto.processarPagamento();

    }
}
