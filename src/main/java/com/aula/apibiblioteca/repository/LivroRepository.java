package com.aula.apibiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aula.apibiblioteca.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, Long> {
  
}
