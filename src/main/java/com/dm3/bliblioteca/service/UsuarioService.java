package com.dm3.bliblioteca.service;

import com.dm3.bliblioteca.DTO.reponse.UsuarioResponseDTO;
import com.dm3.bliblioteca.DTO.request.UsuarioRequestDTO;
import com.dm3.bliblioteca.entity.Usuario;
import com.dm3.bliblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioResponseDTO criarUsuario(UsuarioRequestDTO dto){
        Usuario usuario = new Usuario(dto);
        usuarioRepository.save(usuario);
        return new UsuarioResponseDTO(usuario) ;
    }

    public UsuarioResponseDTO mostrarUsuario(long id){
        Usuario usuario = usuarioRepository.getReferenceById(id);
        return new UsuarioResponseDTO(usuario);
    }
}
