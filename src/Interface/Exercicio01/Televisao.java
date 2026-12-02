package Interface.Exercicio01;

import Interface.Exercicio01.Interface.ControleRemoto;

public class Televisao implements ControleRemoto {

    @Override
    public void ligar(){
        System.out.println("Televisão ligada");
    }

    @Override
    public void desligar() {
        System.out.println("Televisão desligada");
    }
}
