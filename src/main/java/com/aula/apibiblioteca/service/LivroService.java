package com.aula.apibiblioteca.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;

import com.aula.apibiblioteca.dto.LivroRequestDto;
import com.aula.apibiblioteca.dto.LivroResponseDto;
import com.aula.apibiblioteca.mapper.LivroMapper;
import com.aula.apibiblioteca.repository.LivroRepository;

@Service
public class LivroService {
  @Autowired
  private LivroRepository livroRepository;

  public Page<LivroResponseDto> findAll(Pageable pagination) {
    return livroRepository.findAll(pagination).map((u) -> LivroMapper.toDto(u));
  }

  public LivroResponseDto findById(Long id) {
    var livro = livroRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Livro não encontrado!"));
    return LivroMapper.toDto(livro);
  }

  public LivroResponseDto save(LivroRequestDto livroRequestDto) {
    var livro = LivroMapper.toEntity(livroRequestDto);
    return LivroMapper.toDto(livroRepository.save(livro));
  }
}
