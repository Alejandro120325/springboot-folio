package ec.edu.ups.folio.controller;

import ec.edu.ups.folio.repository.UsuarioRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GestionUsuariosController {

    private final UsuarioRepository usuarioRepository;

    public GestionUsuariosController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/gestionUsuarios")
    public String gestionUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "gestion-usuarios";
    }
}
