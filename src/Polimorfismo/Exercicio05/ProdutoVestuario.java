package Polimorfismo.Exercicio05;

public class ProdutoVestuario extends Produto {

    public ProdutoVestuario(String nome, double preco) {
        super(nome, preco);
    }

    @Override
    public double calcularPrecoFinal() {
        return preco * 0.85;
    }
}
