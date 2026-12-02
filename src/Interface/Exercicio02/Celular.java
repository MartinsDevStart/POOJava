package Interface.Exercicio02;

import Interface.Exercicio02.Interfaces.Carregavel;
import Interface.Exercicio02.Interfaces.Conectavel;

public class Celular implements Carregavel, Conectavel {

    private String modelo;

    public Celular(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public void carregar() {
        System.out.println("Celular " + modelo + " carregando...");
    }

    @Override
    public void conectarWifi() {
        System.out.println("Celular " + modelo + " conectado ao wifi");
    }

    @Override
    public void desconectarWifi() {
        System.out.println("Celular " + modelo + " desconectado ao wifi");
    }

}
