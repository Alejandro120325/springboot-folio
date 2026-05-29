package ec.edu.ups.folio.controller;

import ec.edu.ups.folio.model.Usuario;
import ec.edu.ups.folio.repository.UsuarioRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class UsuarioRestController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioRestController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/api/v1/usuarios")
    public Map<String, Usuario> obtenerUsuario() {
        Usuario usuario = usuarioRepository.findById(1L)
                .orElseGet(() -> new Usuario("Luis Teran", "17140325871", "lteran@gmail.com", "lteran", 2, 1));

        Map<String, Usuario> response = new LinkedHashMap<>();
        response.put("Usuario", usuario);
        return response;
    }
}
