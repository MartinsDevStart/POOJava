package Abstração.Exercicio01.Main;

import Abstração.Exercicio01.Cachorro;
import Abstração.Exercicio01.Gato;

public class Program {

    public static void main(String[] args) {

        Cachorro cachorro = new Cachorro("Thor", 6);
        Gato gato = new Gato("Brisa", 11);

        cachorro.exibirInformacoes();

        System.out.println();

        gato.exibirInformacoes();
    }
}
