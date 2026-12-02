package Polimorfismo.Exercicio04.Main;

import Polimorfismo.Exercicio04.Bateria;
import Polimorfismo.Exercicio04.Piano;
import Polimorfismo.Exercicio04.Violao;
import Polimorfismo.Exercicio04.instrumentoMusical;

public class Program {

    static void main(String[] args) {

        instrumentoMusical[] musica = new instrumentoMusical[3];

        musica[0] = new Violao();
        musica[1] = new Bateria();
        musica[2] = new Piano();

        for (int i = 0; i < musica.length; i++) {
            System.out.println(musica[i].tocar());
        }
    }
}
