package br.com.marcio.reginintegracaoarquivo.security.model;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class JwtUser implements UserDetails {

	private static final long serialVersionUID = 1L;

	private final Integer id;
	private final String username;
	private final String password;
	private final String email;
	private final Boolean ativo;
    private final String nome;
	private final Integer area;
	private final Integer tipo;
	private final Collection<? extends GrantedAuthority> authorities;

	public JwtUser(Integer id, 
			       String username, 
			       String password, 
			       String email,
			       Boolean ativo,
			       String nome,
			       Integer area,
			       Integer tipo,
			       Collection<? extends GrantedAuthority> authorities) 
	{
		this.id = id;
		this.username = username;
		this.password = password;
		this.email = email;
		this.ativo = ativo;
		this.nome = nome;
		this.area = area;
		this.tipo = tipo;
		this.authorities = authorities;
	}

	@JsonIgnore
	public Integer getId() {
		return id;
	}

	@Override
	public String getUsername() {
		return username;
	}
	
	public String getEmail()
	{
		return email;
	}
	
	public Integer getArea()
	{
		return area;
	}
	
	public Integer getTipo()
	{
		return tipo;
	}

	@JsonIgnore
	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@JsonIgnore
	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@JsonIgnore
	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@JsonIgnore
	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public boolean isEnabled() {
		return ativo;
	}
	
	public String getNome()
	{
		return nome;
	}
}
