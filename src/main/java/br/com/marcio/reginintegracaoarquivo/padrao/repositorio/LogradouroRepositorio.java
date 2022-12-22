package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Logradouro;


public interface LogradouroRepositorio extends JpaRepository<Logradouro, BigDecimal>
{	
	@Query(value="select l from Logradouro l where l.strDescricao like %?1% and l.decCidade = ?2 order by l.decLogradouro desc")
	List<Logradouro> findLogradouroBystrDescricaoAndDecCidade(String strDescricao, BigDecimal decCidade);

	@Query(value="select nextval('aise.s90logradouro_7102')", nativeQuery=true)
	Integer findLogradouroBySequencial();
	
	@Query(value="select nextval('aise.s90logradouro_3243')", nativeQuery=true)
	Integer findLogradouroBySequencial_RB();
	
	@Query(value="select max(l.decLogradouro) from Logradouro l where l.decCidade = ?1")
	BigDecimal  findLogradouroMaximoByDecCidade(BigDecimal decCidade);

	@Query(nativeQuery = true, value = "select integracaoregin.fnc_obtem_proximo_logradouro(?1);")
	BigDecimal obtemUltimoSeqLogradouro(BigDecimal idCidadeCliente);
	
}
