package Interface.Exercicio01.Main;

import Interface.Exercicio01.ArCondicionado;
import Interface.Exercicio01.Interface.ControleRemoto;
import Interface.Exercicio01.Televisao;

public class Program {

    public static void main(String[] args) {

        ControleRemoto controle = new Televisao();
        ControleRemoto controle1 = new ArCondicionado();

        controle.ligar();
        controle.desligar();

        System.out.println();

        controle1.ligar();
        controle1.desligar();

    }
}
