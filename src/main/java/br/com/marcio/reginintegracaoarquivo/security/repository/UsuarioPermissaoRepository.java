package br.com.marcio.reginintegracaoarquivo.security.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import br.com.marcio.reginintegracaoarquivo.security.model.UsuarioPermissao;

public interface UsuarioPermissaoRepository extends JpaRepository<UsuarioPermissao, Integer> {
	@Query(value="SELECT u "
			+ "     FROM UsuarioPermissao as u "
			+ "    RIGHT JOIN u.permissao   as p "
			+ "    WHERE u.intIdUsuarioPermissao = ?1 ")
	List<UsuarioPermissao> buscaPermissoesIntIdUsuarioPermissao(Integer intIdUsuarioPermissao);

	
	@Query(value="SELECT u "
			+ "     FROM UsuarioPermissao as u "
			+ "    RIGHT JOIN u.permissao   as p "
			+ "    WHERE u.intIdUsuarioPermissao = ?1 "
			+ "      AND p.strNomePermissao = ?2 ")
	UsuarioPermissao buscaPermissoesIntIdUsuarioNomePermissao(Integer intIdUsuario, String strNomePermissao);
	
	@Modifying
	@Transactional
	@Query(value="DELETE FROM geral.permissoesusuarios as u "
			   + " WHERE u.id_usuario =  ?1 "
			   + "   AND u.id_permissao not in(?2)", nativeQuery=true)
	void deletePermissoesNotIn(Integer intIdUsuario, List<Integer> intIdPermisao);

	@Modifying
	@Transactional	
	@Query(value="DELETE "
			+ "     FROM UsuarioPermissao as u "
			+ "    WHERE u.intIdUsuarioPermissao = ?1 ")
	void apagaPermissaoIdUsuario(Integer intIdUsuario);
	

}
