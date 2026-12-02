package Interface.Exercicio02;

import Interface.Exercicio02.Interfaces.Carregavel;
import Interface.Exercicio02.Interfaces.Conectavel;

public class Notebook implements Carregavel, Conectavel {

    private String marca;

    public Notebook(String marca) {
        this.marca = marca;
    }

    @Override
    public void carregar() {
        System.out.println("Notebook " + marca + " carregando...");
    }

    @Override
    public void conectarWifi() {
        System.out.println("Notebook " + marca + " conectado ao wifi");
    }

    @Override
    public void desconectarWifi() {
        System.out.println("Notebook " + marca + " desconectado ao wifi");
    }
}
