package Polimorfismo.Exercicio03;

public class Quadrado extends Forma {

    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    public double calcularArea() {
        return (lado * lado);
    }
}
