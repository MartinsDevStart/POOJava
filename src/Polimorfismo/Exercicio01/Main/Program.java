package Polimorfismo.Exercicio01.Main;

import Polimorfismo.Exercicio01.Animais;
import Polimorfismo.Exercicio01.Cachorro;
import Polimorfismo.Exercicio01.Gato;
import Polimorfismo.Exercicio01.Vaca;

public class Program {

    static void main(String[] args) {

        Animais cachorro = new Cachorro();
        Animais gato = new Gato();
        Animais vaca = new Vaca();

        cachorro.emitirSom();
        System.out.println();
        gato.emitirSom();
        System.out.println();
        vaca.emitirSom();
    }
}
