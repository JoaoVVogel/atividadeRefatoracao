package br.com.nogueiranogueira.aularefatoracao.solidproject.service.email;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.stereotype.Service;

import java.util.Properties;

@Service
public class SmtpEmailService implements EmailService {

    @Override
    public void sendEmail(String to, String subject, String body) {
        System.out.println("Enviando email para: " + to);
        System.out.println("Assunto: " + subject);
        System.out.println("Corpo: " + body);
        Properties prop = new Properties();
        prop.put("mail.smtp.host", "smtp.office365.com");
        prop.put("mail.smtp.port", "587");
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.starttls.enable", "true");
        try {
            System.out.println("E-mail enviado com sucesso (Simulado)!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
