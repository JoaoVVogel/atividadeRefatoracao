package br.com.nogueiranogueira.aularefatoracao.solidproject.service.strategy;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;

public interface UserCreationStrategy {
    boolean supports(String type);
    Usuario create(UsuarioDTO dto);
}
