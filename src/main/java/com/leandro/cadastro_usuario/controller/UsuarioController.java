package com.leandro.cadastro_usuario.controller;

import com.leandro.cadastro_usuario.business.service.UsuarioService;
import com.leandro.cadastro_usuario.infrastructure.model.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> salvarUsuario(@RequestBody Usuario usuario) {
        // Qualquer resposta HTTP será exibida
        usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam String email) {
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletaUsuarioPorEmail(@RequestParam String email) {
        usuarioService.deletaUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }

    // Atualiza tudo, serve para todos os cados
    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorId(@RequestParam Integer id,
                                                      @RequestBody Usuario usuario) {
        usuarioService.atualizarUsuarioPorId(id, usuario);
        return ResponseEntity.ok().build();
    }

    // Dessa forma estamos expondo a nossa entity (NÃO É O MAIS ADEQUADO)
    // SEMPRE USAR O PADRAO DE DTO (Transferencia de objeto de uma classe para outra)
    // Dessa forma se eu tiver um campo de senha vou expor para o user final
}
