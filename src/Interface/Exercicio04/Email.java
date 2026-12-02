package Interface.Exercicio04;

import Interface.Exercicio04.Interface.Notificacao;

public class Email implements Notificacao {

    private String enderecoEmail;

    public Email(String enderecoEmail) {
        this.enderecoEmail = enderecoEmail;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando e-mail para " + enderecoEmail + ": " + mensagem);
    }
}
