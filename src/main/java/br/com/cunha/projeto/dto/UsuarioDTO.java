package br.com.cunha.projeto.dto;

import org.springframework.beans.BeanUtils;

import br.com.cunha.projeto.entity.UsuarioEntity;

public class UsuarioDTO {
	
	private Long id;
	private String nome;
	private String login;
	private String senha;
	private String email;
	
	// construtor que traduz os dados do entity para o dto 
	public UsuarioDTO(UsuarioEntity usuario) {
		BeanUtils.copyProperties(usuario, this);
	}
	
	// precisa ter um construtor vazio por padrão
	public UsuarioDTO() {
		
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getLogin() {
		return login;
	}
	public void setLogin(String login) {
		this.login = login;
	}
	public String getSenha() {
		return senha;
	}
	public void setSenha(String senha) {
		this.senha = senha;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	

}
