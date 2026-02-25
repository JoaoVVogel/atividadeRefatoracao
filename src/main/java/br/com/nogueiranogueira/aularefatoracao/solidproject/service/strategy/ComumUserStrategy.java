package br.com.nogueiranogueira.aularefatoracao.solidproject.service.strategy;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class ComumUserStrategy implements UserCreationStrategy {

    @Override
    public boolean supports(String type) {
        return "COMUM".equalsIgnoreCase(type);
    }

    @Override
    public Usuario create(UsuarioDTO dto) {
        if (dto.email() == null || !dto.email().contains("@")) {
            throw new IllegalArgumentException("E-mail inválido");
        }
        Usuario usuario = new Usuario(dto.nome(), dto.email(), dto.tipo());
        usuario.setPontos(0);
        return usuario;
    }
}
