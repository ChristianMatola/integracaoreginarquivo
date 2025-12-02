package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ObservacaoCadastro;


public interface ObservacaoCadastroRepositorio extends JpaRepository<ObservacaoCadastro, BigDecimal>
{
	@Query("select count(x) "
			+ " from ObservacaoCadastro  x "
			+ " where x.tipocadastro = ?1 "
			+ "   and x.cadastrogeral = ?2 ")
	BigDecimal findTotalSequenciaObservacaoCadastro(BigDecimal decTipoCadastro, BigDecimal decCadastroGeral);
}

