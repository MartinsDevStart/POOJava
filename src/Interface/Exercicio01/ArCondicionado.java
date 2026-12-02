package Interface.Exercicio01;

import Interface.Exercicio01.Interface.ControleRemoto;

public class ArCondicionado implements ControleRemoto {

    @Override
    public void ligar() {
        System.out.println("Ar-condicionado ligado");
    }

    @Override
    public void desligar() {
        System.out.println("Ar-condicionado desligado");
    }
}
