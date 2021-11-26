package br.com.marcio.reginintegracaoarquivo.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import br.com.marcio.reginintegracaoarquivo.security.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer>, UsuarioDinamicoRepositorio{
	public Usuario findByStrLoginUsuario(String strLoginUsuario);
	public Usuario findByIntIdUsuario(Integer intIdUSuario);

}
