package com.aula.apibiblioteca.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aula.apibiblioteca.dto.LivroRequestDto;
import com.aula.apibiblioteca.dto.LivroResponseDto;
import com.aula.apibiblioteca.service.LivroService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/livros")
public class LivroController {
  @Autowired
  private LivroService livroService;

  @GetMapping
  public ResponseEntity<Page<LivroResponseDto>> findAll(@PageableDefault(size = 10) Pageable pagination) {
    return ResponseEntity.ok(livroService.findAll(pagination));
  }

  @GetMapping("/{id}")
  public ResponseEntity<LivroResponseDto> findById(@PathVariable Long id) {
    LivroResponseDto livroResponseDto = livroService.findById(id);
    return ResponseEntity.ok(livroResponseDto);
  }

  @PostMapping
  public ResponseEntity<?> save(@RequestBody @Valid LivroRequestDto livroRequestDto) {
    var livroCreated = livroService.save(livroRequestDto);
    return ResponseEntity.status(201).body(livroCreated);
  }
}
