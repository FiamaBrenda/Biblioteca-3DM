package com.dm3.bliblioteca.entity;

import com.dm3.bliblioteca.DTO.request.CarteirinhaRequestDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

@Entity

public class Carteirinha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long numeroCarteira;
    private LocalDate dataEmissao;

    @OneToOne
    private Usuario usuario;

    public Carteirinha(Usuario usuario) {
        this.usuario = usuario.getCarteirinha().getUsuario();
        this.dataEmissao = LocalDate.now();
    }



}
