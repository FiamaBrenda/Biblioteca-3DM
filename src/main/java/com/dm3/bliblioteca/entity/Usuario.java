package com.dm3.bliblioteca.entity;

import com.dm3.bliblioteca.DTO.request.UsuarioRequestDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private String email;

    @OneToMany(mappedBy = "usuario")
    private List<Emprestimo> emprestimos = new ArrayList<>();

    @OneToOne
    private Carteirinha carteirinha;

    public Usuario(UsuarioRequestDTO dto) {
        this.nome = nome;
        this.email = email;
    }

}
