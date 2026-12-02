package Herança.Exercicio04.Main;

import Herança.Exercicio04.Cachorro;
import Herança.Exercicio04.Gato;

public class Program {

    public static void main(String[] args) {

        Cachorro cachorro = new Cachorro("Thor", 5, "Dobermann");
        Gato gato = new Gato("Brisa", 11, "Preta");

        cachorro.exibirCachorro();

        System.out.println();

        gato.exibirGato();
    }
}
