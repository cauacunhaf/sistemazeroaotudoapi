package br.com.cunha.projeto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.cunha.projeto.entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long>{

}
