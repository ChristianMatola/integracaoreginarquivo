package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.MobiliarioSituacao;


public interface MobiliarioSituacaoRepositorio extends JpaRepository<MobiliarioSituacao, BigDecimal> 
{
	@Query("select count(*) from MobiliarioSituacao where cadastrogeral = ?1")
	Integer findMaxSequencial(BigDecimal decCadastroGeral);
	
	@Modifying
	@Transactional
	@Query(value="update aise.tribmobiliarioSituacao set atual = 'N' where cadastrogeral = ?1", nativeQuery=true)
	void atualizaAtualNao(BigDecimal decCadastroGeral);
	
	
	
}
