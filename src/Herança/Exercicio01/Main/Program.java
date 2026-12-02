package Herança.Exercicio01.Main;

import Herança.Exercicio01.Aluno;

public class Program {

    public static void main(String[] args) {

        Aluno aluno = new Aluno();

        aluno.setNome("Pedro");
        aluno.setIdade(18);
        aluno.setMatricula("3A");
        aluno.setCurso("DS");

        aluno.apresentar();
        aluno.exibirDadosAlunos();

    }
}
