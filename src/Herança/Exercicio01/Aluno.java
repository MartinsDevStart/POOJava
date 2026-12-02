package Herança.Exercicio01;

public class Aluno extends Pessoa {

    private String matricula;
    private String curso;

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public void exibirDadosAlunos() {
        System.out.println("Matricula: " + getMatricula());
        System.out.println("Curso: " + getCurso());
    }
}
