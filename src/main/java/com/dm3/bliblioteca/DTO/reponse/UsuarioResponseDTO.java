package com.dm3.bliblioteca.DTO.reponse;

import com.dm3.bliblioteca.entity.Usuario;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDTO {

    private long id;
    private String nome;
    private String email;
    private Long carteirinha;

    public UsuarioResponseDTO(Usuario usuario) {
        this.id = usuario.getId();;
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
        this.carteirinha = usuario.getCarteirinha().getNumeroCarteira();
    }

}
