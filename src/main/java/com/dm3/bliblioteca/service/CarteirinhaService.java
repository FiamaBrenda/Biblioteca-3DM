package com.dm3.bliblioteca.service;

import com.dm3.bliblioteca.DTO.reponse.CarteirinhaResponseDTO;
import com.dm3.bliblioteca.DTO.reponse.UsuarioResponseDTO;
import com.dm3.bliblioteca.DTO.request.CarteirinhaRequestDTO;
import com.dm3.bliblioteca.DTO.request.UsuarioRequestDTO;
import com.dm3.bliblioteca.entity.Carteirinha;
import com.dm3.bliblioteca.entity.Usuario;
import com.dm3.bliblioteca.repository.CarteirinhaRepository;
import com.dm3.bliblioteca.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class CarteirinhaService {

    private final CarteirinhaRepository carteirinhaRepository;
    private final UsuarioRepository usuarioRepository;

    public CarteirinhaService(CarteirinhaRepository carteirinhaRepository, UsuarioRepository usuarioRepository) {
        this.carteirinhaRepository = carteirinhaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public CarteirinhaResponseDTO criarCarteira(CarteirinhaRequestDTO dto){
        Usuario usuario = usuarioRepository.getReferenceById(dto.getUsuarioId());
        Carteirinha carteirinha = new Carteirinha(usuario);
        carteirinhaRepository.save(carteirinha);
        return new CarteirinhaResponseDTO(carteirinha) ;
    }
}
