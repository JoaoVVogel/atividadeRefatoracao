package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.repository.UsuarioRepository;
import br.com.nogueiranogueira.aularefatoracao.solidproject.service.email.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioMailSenderService {

    private final EmailService emailService;

    @Autowired
    public UsuarioMailSenderService(EmailService emailService) {
        this.emailService = emailService;
    }

    public void enviarEmailBoasVindas(String email) {
        // Lógica para enviar email de boas-vindas
        String assunto = "Bem-vindo ao nosso sistema!";
        String mensagem = "Olá! Obrigado por se cadastrar em nosso sistema.";
        emailService.sendEmail(email, assunto, mensagem);
    }
}
