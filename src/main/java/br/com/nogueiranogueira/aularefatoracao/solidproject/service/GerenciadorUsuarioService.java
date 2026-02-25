package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import br.com.nogueiranogueira.aularefatoracao.solidproject.repository.UsuarioRepository;
import br.com.nogueiranogueira.aularefatoracao.solidproject.service.strategy.UserCreationStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GerenciadorUsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final List<UserCreationStrategy> strategies;
    private final UsuarioMailSenderService mailSenderService;

    @Autowired
    public GerenciadorUsuarioService(UsuarioRepository usuarioRepository,
                                     List<UserCreationStrategy> strategies,
                                     UsuarioMailSenderService mailSenderService) {
        this.usuarioRepository = usuarioRepository;
        this.strategies = strategies;
        this.mailSenderService = mailSenderService;
    }

    public long contarPorTipo(String tipo) {
        return usuarioRepository.countByTipo(tipo);
    }

    public Usuario criarUsuario(UsuarioDTO dto) {
        if (usuarioRepository.findByEmail(dto.email()).isPresent()) {
            throw new IllegalArgumentException("E-mail já cadastrado");
        }

        UserCreationStrategy strategy = strategies.stream()
                .filter(s -> s.supports(dto.tipo()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Tipo de usuário inválido: " + dto.tipo()));

        Usuario usuario = strategy.create(dto);
        Usuario salvo = usuarioRepository.save(usuario);
        
        try {
            mailSenderService.enviarEmailBoasVindas(salvo.getEmail());
        } catch (Exception e) {
            System.err.println("Erro ao enviar email: " + e.getMessage());
        }
        
        return salvo;
    }
}
