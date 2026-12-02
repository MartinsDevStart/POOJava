package Interface.Exercicio04.Main;

import Interface.Exercicio04.Email;
import Interface.Exercicio04.Interface.Notificacao;
import Interface.Exercicio04.SMS;
import Interface.Exercicio04.WhatsApp;

public class Program {

    public static void main(String[] args) {

        Notificacao[] notificacao = new Notificacao[3];

        notificacao[0] = new Email("martins.devstart@gmail.com");
        notificacao[1] = new SMS("(00) 4002-8922");
        notificacao[2] = new WhatsApp("(00) 4002-8922");

        for (int i = 0; i < notificacao.length; i++) {
            notificacao[i].enviar("Pedido confirmado!");
        }
    }
}
