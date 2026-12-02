package Polimorfismo.Exercicio05;

public class ProdutoAlimenticio extends Produto {

    public ProdutoAlimenticio(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double calcularPrecoFinal() {
        return preco * 0.95;
    }
}
