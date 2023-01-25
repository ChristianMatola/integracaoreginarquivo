package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.MobiliarioAtividade;

public interface MobiliarioAtividadeRepositorio extends JpaRepository<MobiliarioAtividade, BigDecimal> {

	List<MobiliarioAtividade> findByTipocadastroAndCadastrogeral(BigDecimal tipocadastro, BigDecimal cadastrogeral);
	
	@Modifying
	@Transactional
	@Query(value="delete from aise.tribmobiliarioatividade where tipocadastro = 2 and cadastrogeral = ?", nativeQuery=true)
	void deleteByCadastrogeral(BigDecimal cadastrogeral);
}
