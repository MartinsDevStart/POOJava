package Encapsulamento.Exercicio03.Main;

import Encapsulamento.Exercicio03.Aluno;

public class Program {

    public static void main(String[] args) {

        Aluno aluno = new Aluno();

        aluno.setNome("Pedro");
        aluno.setNota1(7.0);
        aluno.setNota2(8.0);

        double media = aluno.calcularMedia();
        System.out.println("A sua média foi: " + media);
        aluno.verificarSituacao(media);
    }
}
