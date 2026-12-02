package Abstração.Exercicio02;

public class Retangulo extends Forma{

    private double largura;
    private double altura;

    public Retangulo(String cor, double largura, double altura) {
        super(cor);
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public void calcularArea() {
        double area = (largura * altura);
        System.out.println(area);
    }
}
