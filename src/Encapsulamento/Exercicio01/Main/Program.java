package Encapsulamento.Exercicio01.Main;

import Encapsulamento.Exercicio01.Pessoa;

public class Program {

   public static void main(String[] args) {

       Pessoa pessoa = new Pessoa();

       pessoa.setNome("Pedro Martins");
       pessoa.setIdade(18);

       pessoa.apresentar(pessoa.getNome(), pessoa.getIdade());
    }
}
