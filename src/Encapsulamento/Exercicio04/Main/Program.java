package Encapsulamento.Exercicio04.Main;

import Encapsulamento.Exercicio04.contaBancaria;

public class Program {

    public static void main(String[] args) {

        contaBancaria conta = new contaBancaria();

        conta.depositar(1500.0);
        conta.sacar(1000.0);

        System.out.println("Restante: " + conta.getSaldo());

    }
}
