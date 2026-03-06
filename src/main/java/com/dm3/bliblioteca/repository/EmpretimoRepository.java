package com.dm3.bliblioteca.repository;

import com.dm3.bliblioteca.entity.Emprestimo;
import com.dm3.bliblioteca.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpretimoRepository extends JpaRepository<Emprestimo, Long> {
}
