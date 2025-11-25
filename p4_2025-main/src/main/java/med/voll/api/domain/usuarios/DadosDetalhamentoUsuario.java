package med.voll.api.domain.usuarios;

import java.util.Map;

public record DadosDetalhamentoUsuario(Long id,
                                       String login){

    public DadosDetalhamentoUsuario(Usuario usuario){
        this(usuario.getId(), usuario.getLogin());
    }
}
