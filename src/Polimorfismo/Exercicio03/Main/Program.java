package Polimorfismo.Exercicio03.Main;

import Polimorfismo.Exercicio03.Circulo;
import Polimorfismo.Exercicio03.Forma;
import Polimorfismo.Exercicio03.Quadrado;
import Polimorfismo.Exercicio03.Retangulo;

public class Program {

    static void main(String[] args) {

        Forma[] formas = new Forma[3];

        formas[0] = new Circulo(0.5);
        formas[1] = new Retangulo(0.3, 0.9);
        formas[2] = new Quadrado(0.5);

        for (int i = 0; i < formas.length; i++) {
            System.out.println(formas[i].getClass().getSimpleName() + ": " + formas[i].calcularArea());
        }

    }
}
