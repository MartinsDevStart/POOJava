package Herança.Exercicio05.Main;

import Herança.Exercicio05.Desenvolvedor;
import Herança.Exercicio05.Designer;

public class Program {

    public static void main(String[] args) {

        Desenvolvedor desenvolvedor = new Desenvolvedor("Pedro", 2600.0, "Java");
        Designer designer = new Designer("Guilherme", 2500.0, "Figma");

        desenvolvedor.exibirDesenvolvedor();

        System.out.println();

        designer.exibirDesigner();
    }
}
