package med.voll.api.controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.domain.usuarios.DadosCadastroUsuario;
import med.voll.api.domain.usuarios.DadosDetalhamentoUsuario;
import med.voll.api.domain.usuarios.Usuario;
import med.voll.api.domain.usuarios.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("cadastro")
public class UsuarioController {
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UsuarioRepository rep;

    @PostMapping
    @Transactional
    public ResponseEntity cadastro(@RequestBody
                                   @Valid DadosCadastroUsuario dados,
                                   UriComponentsBuilder uriBuilder) {

        if (rep.findByLogin(dados.login())!= null){
            return ResponseEntity.badRequest().body("Login já cadastrado!");
        }
        
        var senhaCriptografada = passwordEncoder.encode(dados.senha());
        var usuario = new Usuario(dados.login(), senhaCriptografada);
        var uri = uriBuilder.path("/cadastro/{id}").buildAndExpand(new DadosDetalhamentoUsuario(usuario)).toUri();

        rep.save(usuario);
        return ResponseEntity.created(uri).body(new DadosDetalhamentoUsuario(usuario));
    }
}
