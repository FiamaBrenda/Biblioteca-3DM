package com.dm3.bliblioteca.DTO.reponse;

import com.dm3.bliblioteca.entity.Carteirinha;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CarteirinhaResponseDTO {

    private long numeroCarteira;
    private long usuarioId;
    private String nome;

    public CarteirinhaResponseDTO(Carteirinha carteirinha) {
        this.numeroCarteira = carteirinha.getNumeroCarteira();
        this.usuarioId = carteirinha.getUsuario().getId();
        this.nome = carteirinha.getUsuario().getNome();
    }
}
