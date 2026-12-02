package Herança.Exercicio03;

public class Carro extends Veiculo{

    private int quantidadePortas;

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    public void abrirPortas() {
        System.out.println("Portas abertas");
    }

}
