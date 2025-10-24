package com.rodolfo.library.BookSystem.repository;

import com.rodolfo.library.BookSystem.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface JpaLivroRepository extends JpaRepository<Livro, UUID> {
}