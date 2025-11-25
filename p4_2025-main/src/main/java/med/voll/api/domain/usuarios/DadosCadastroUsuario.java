package med.voll.api.domain.usuarios;

import jakarta.validation.constraints.NotBlank;

public record DadosCadastroUsuario(@NotBlank(message =  "Login é obrigatorio!")
                                      String login,
                                   @NotBlank(message = "Senha é obrigatorio!")
                                      String senha){
}
