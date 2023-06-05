package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ObservacaoCadastro;


public interface ObservacaoCadastroRepositorio extends JpaRepository<ObservacaoCadastro, BigDecimal>
{
	@Query("select count(*) "
			+ " from ObservacaoResposta as or "
			+ " where or.tipocadastro = ?1 "
			+ "   and or.cadastrogeral = ?2 ")
	BigDecimal findTotalSequenciaObservacaoCadastro(BigDecimal intTipoCadastro, BigDecimal intCadastroGeral);
}

