package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Bairro;
//import br.com.marcio.reginintegracaoarquivo.padrao.util.UtilConfiguracao;


public interface BairroRepositorio extends JpaRepository<Bairro, BigDecimal>
{
	//String ssss = UtilConfiguracao.caminho_relatorio;
	@Query(value="select b from Bairro b where b.strDescricao like ?1 and b.decCidade = ?2 order by b.decBairro desc")
	List<Bairro> findBairroByStrDescricaoAndDecCidade(String strDescricao, BigDecimal decCidade);
	
	@Query(value="select nextval('aise.s90bairro_7102')", nativeQuery=true)
	Integer findBairroBySequencial();

	@Query(value="select nextval('aise.s90bairro_3243')", nativeQuery=true)
	Integer findBairroBySequencial_Rb();
	
	Bairro findByStrDescricaoLike(String strDescricao);
	Bairro findByStrDescricao(String strDescricao);
	
	@Query(value="select nextval(?1)", nativeQuery=true)
	Integer findByUltimo(String nomeSeq);
	
	@Query(nativeQuery = true, value = "select integracaoregin.fnc_obtem_proximo_bairro(?1);")
	BigDecimal obtemUltimoSeqBairro(BigDecimal idCidadeCliente);
}

