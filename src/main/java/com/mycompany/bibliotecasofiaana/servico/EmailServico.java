package com.mycompany.bibliotecasofiaana.servico;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

/**
 * Envia e-mails via SMTP (Jakarta Mail, já incluso no GlassFish).
 *
 * CONFIGURE ANTES DE USAR (exemplo com Gmail):
 *  1. Ative a verificação em 2 etapas na conta Google.
 *  2. Crie uma "Senha de app" em https://myaccount.google.com/apppasswords
 *  3. Coloque o e-mail em REMETENTE e a senha de app (16 letras) em SENHA_APP.
 *
 * Se o envio falhar, o link é mostrado no console (Output do servidor)
 * para que seja possível testar mesmo assim.
 */
public class EmailServico {

    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String SMTP_PORTA = "587";
    private static final String REMETENTE = "seuemail@gmail.com";
    private static final String SENHA_APP = "sua_senha_de_app";

    public static boolean enviarLinkRecuperacao(String destino, String nomeUsuario, String link) {
        System.out.println("[Recuperação de senha] Link para " + destino + ": " + link);

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORTA);

        Session sessao = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(REMETENTE, SENHA_APP);
            }
        });

        try {
            Message msg = new MimeMessage(sessao);
            msg.setFrom(new InternetAddress(REMETENTE, "Biblioteca Sofia Ana"));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destino));
            msg.setSubject("Recuperação de senha - Biblioteca Sofia Ana");
            String html = "<p>Olá, <b>" + nomeUsuario + "</b>!</p>"
                    + "<p>Recebemos um pedido para redefinir sua senha. Clique no link abaixo:</p>"
                    + "<p><a href=\"" + link + "\">Redefinir minha senha</a></p>"
                    + "<p>O link vale 30 minutos e só pode ser usado uma vez.</p>"
                    + "<p>Se você não fez esse pedido, ignore este e-mail.</p>";
            msg.setContent(html, "text/html; charset=UTF-8");
            Transport.send(msg);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
