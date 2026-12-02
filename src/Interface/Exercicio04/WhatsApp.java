package Interface.Exercicio04;

import Interface.Exercicio04.Interface.Notificacao;

public class WhatsApp implements Notificacao {

    private String numeroTelefone;

    public WhatsApp(String numeroTelefone) {
        this.numeroTelefone = numeroTelefone;
    }

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando mensagem para " + numeroTelefone + ": " + mensagem);
    }
}
