package com.meuexemplo.controle_de_pessoas.service;

import com.meuexemplo.controle_de_pessoas.model.MensagemEmail;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    public void enviar(MensagemEmail mensagem) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();

        // O parâmetro 'true' habilita suporte a multipart e envio de HTML
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

        helper.setFrom(mensagem.getRemetente());
        helper.setSubject(mensagem.getAssunto());
        helper.setText(mensagem.getMensagem(), true);

        // Converte a lista de destinatários num array de strings exigido pelo helper
        helper.setTo(mensagem.getDestinatarios().toArray(new String[0]));

        javaMailSender.send(mimeMessage);
    }
}