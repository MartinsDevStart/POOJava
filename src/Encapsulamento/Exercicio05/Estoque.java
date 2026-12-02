package Encapsulamento.Exercicio05;

public class Estoque {

    private String nomeProduto;
    private int quantidade;
    private double precoUnitario;

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            System.out.println("Não é permitido quantidade negativa");
        }
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        if (precoUnitario <= 0) {
            System.out.println("Não é permitido preço menor ou igual a zero!");
        }
        this.precoUnitario = precoUnitario;
    }

    public int adicionarEstoque(int quantidade) {
        return quantidade =+ quantidade;
    }

    public int removerEstoque(int quantidade) {
        return quantidade =- quantidade;
    }

    public void calcularValorTotal() {
        
    }


}
