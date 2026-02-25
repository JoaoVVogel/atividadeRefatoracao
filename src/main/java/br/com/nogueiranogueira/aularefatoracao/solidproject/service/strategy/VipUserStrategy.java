package br.com.nogueiranogueira.aularefatoracao.solidproject.service.strategy;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.UsuarioVIP;
import org.springframework.stereotype.Component;

@Component
public class VipUserStrategy implements UserCreationStrategy {

    @Override
    public boolean supports(String type) {
        return "VIP".equalsIgnoreCase(type);
    }

    @Override
    public Usuario create(UsuarioDTO dto) {
        if (dto.email() == null || !dto.email().contains("@")) {
            throw new IllegalArgumentException("E-mail inválido");
        }
        if (dto.idade() == null || dto.idade() < 18) {
            throw new IllegalArgumentException("Usuário deve ser maior de idade");
        }
        UsuarioVIP usuario = new UsuarioVIP();
        usuario.setNome(dto.nome());
        usuario.setEmail(dto.email());
        usuario.setTipo(dto.tipo());
        usuario.setPontos(100);
        usuario.setTemCartaoFidelidade(true);
        return usuario;
    }
}
