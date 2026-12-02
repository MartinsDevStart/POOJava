package Encapsulamento.Exercicio04;

public class contaBancaria {

    private String titular;
    private double saldo;

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double depositar(double valor) {
        if (saldo <= 0) {
            System.out.println("Não é permitido abaixo ou igual a 0!");
        }
        return this.saldo =+ valor;
    }

    public double sacar(double valor) {
        if (saldo <= 0) {
            System.out.println("Não é permitido abaixo ou igual a 0!");
        } else if (saldo < saldo) {
            System.out.println("Só é permitido sacar o que tem na conta!");
        }
        return this.saldo =- valor;
    }


}
