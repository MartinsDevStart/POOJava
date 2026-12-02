package Herança.Exercicio03.Main;

import Herança.Exercicio03.Carro;
import Herança.Exercicio03.Moto;

public class Program {

    public static void main(String[] args) {

        Carro carro = new Carro();
        Moto moto = new Moto();

        carro.setMarca("Porshe");
        carro.setModelo("911");
        carro.setAno(2027);
        carro.setQuantidadePortas(2);
        carro.exibirinformacoes();
        System.out.println("Quantidade de portas:" + carro.getQuantidadePortas());
        carro.abrirPortas();

        System.out.println();

        moto.setMarca("Yamaha");
        moto.setModelo("R15");
        moto.setAno(2027);
        moto.setCilindradas(150);
        moto.exibirinformacoes();
        System.out.println("Cilindradas: " + moto.getCilindradas());
        moto.empinar();


    }
}
