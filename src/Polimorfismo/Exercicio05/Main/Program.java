package Polimorfismo.Exercicio05.Main;

import Polimorfismo.Exercicio05.Carrinho;
import Polimorfismo.Exercicio05.ProdutoAlimenticio;
import Polimorfismo.Exercicio05.ProdutoEletronico;
import Polimorfismo.Exercicio05.ProdutoVestuario;

public class Program {

    static void main(String[] args) {

       Carrinho carrinho = new Carrinho();

        ProdutoEletronico eletronico = new ProdutoEletronico("Notebook", 100.0);
        ProdutoAlimenticio alimenticio = new ProdutoAlimenticio("Arroz", 100.0);
        ProdutoVestuario vestuario = new ProdutoVestuario("Camisa", 100.0);

        carrinho.exibirPrecoFinal(eletronico);
        carrinho.exibirPrecoFinal(alimenticio);
        carrinho.exibirPrecoFinal(vestuario);
    }
}
