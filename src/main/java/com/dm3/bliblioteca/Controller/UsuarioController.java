package com.dm3.bliblioteca.Controller;

import com.dm3.bliblioteca.DTO.request.UsuarioRequestDTO;
import com.dm3.bliblioteca.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }


    @PostMapping
    public ResponseEntity<?> criarUsuario(@RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.ok(usuarioService.criarUsuario(dto));
    }

    @GetMapping
    public ResponseEntity<?> mostrarUsuario(@RequestBody Long id){
        return ResponseEntity.ok(usuarioService.mostrarUsuario(id));
    }
}
