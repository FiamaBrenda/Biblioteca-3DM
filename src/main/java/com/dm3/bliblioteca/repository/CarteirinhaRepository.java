package com.dm3.bliblioteca.repository;

import com.dm3.bliblioteca.entity.Carteirinha;
import com.dm3.bliblioteca.entity.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarteirinhaRepository extends JpaRepository<Carteirinha, Long> {
}
