package Abstração.Exercicio02.Main;

import Abstração.Exercicio02.Circulo;
import Abstração.Exercicio02.Retangulo;

public class Program {

    public static void main(String[] args) {

        Circulo circulo = new Circulo("Preto", 10.0);
        Retangulo retangulo = new Retangulo("Vermelho", 5.0, 15.0);

        circulo.exibirCor();
        circulo.calcularArea();

        System.out.println();

        retangulo.exibirCor();
        retangulo.calcularArea();
    }
}
