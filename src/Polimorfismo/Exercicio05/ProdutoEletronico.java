package Polimorfismo.Exercicio05;

public class ProdutoEletronico extends Produto {

    public ProdutoEletronico(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double calcularPrecoFinal() {
        return preco * 0.90;
    }
}