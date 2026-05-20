package com.aula.apibiblioteca.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="tb_livros")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Livro {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(length=255, nullable = false)
  private String titulo;

  @Column(length=255, nullable = false)
  private String autor;

  @Column(nullable = false)
  private Integer quantidade;
}
