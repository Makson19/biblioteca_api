package com.aula.apibiblioteca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.aula.apibiblioteca.dto.UsuarioEmailRequestDto;
import com.aula.apibiblioteca.dto.UsuarioRequestDto;
import com.aula.apibiblioteca.dto.UsuarioResponseDto;
import com.aula.apibiblioteca.mapper.UsuarioMapper;
import com.aula.apibiblioteca.model.Usuario;
import com.aula.apibiblioteca.repository.UsuarioRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class UsuarioService {
  @Autowired
  private UsuarioRepository usuarioRepository;

  public Page<UsuarioResponseDto> findAll(Pageable pagination) {
    return usuarioRepository.findAll(pagination).map((u) -> UsuarioMapper.toDto(u));
  }

  public UsuarioResponseDto findById(Long id) {
    var usuario = usuarioRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Usuário não Encontrado"));
    return UsuarioMapper.toDto(usuario);
  }

  public UsuarioResponseDto save(UsuarioRequestDto usuarioRequestDto) {
    var usuario = UsuarioMapper.toEntity(usuarioRequestDto);
    return UsuarioMapper.toDto(usuarioRepository.save(usuario));
  }

  public UsuarioResponseDto update(Long id, UsuarioRequestDto usuarioRequestDto) {
    Usuario usuarioTemp = usuarioRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Usuário não Encontrado"));
    usuarioTemp.setNome(usuarioRequestDto.nome());
    usuarioTemp.setEmail(usuarioRequestDto.email());
    return UsuarioMapper.toDto(usuarioRepository.save(usuarioTemp));
  }

  public void deleteById(Long id) {
    findById(id);
    usuarioRepository.deleteById(id);
  }

  public UsuarioResponseDto updateEmail(Long id, UsuarioEmailRequestDto emailDto) {
    Usuario usuarioTemp = usuarioRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Usuário não Encontrado"));
    usuarioTemp.setEmail(emailDto.email());
    return UsuarioMapper.toDto(usuarioRepository.save(usuarioTemp));
  }
}
