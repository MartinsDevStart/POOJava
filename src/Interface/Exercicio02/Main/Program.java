package Interface.Exercicio02.Main;

import Interface.Exercicio02.Celular;
import Interface.Exercicio02.Notebook;

public class Program {

    public static void main(String[] args) {

        Celular celular = new Celular("16 Pro");
        Notebook notebook = new Notebook("Lenovo");

        celular.carregar();
        celular.conectarWifi();
        celular.desconectarWifi();
        System.out.println();
        notebook.carregar();
        notebook.conectarWifi();
        notebook.desconectarWifi();
    }
}
