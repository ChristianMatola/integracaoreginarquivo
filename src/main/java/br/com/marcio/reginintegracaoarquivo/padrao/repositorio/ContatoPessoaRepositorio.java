package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ContatoPessoa;

public interface ContatoPessoaRepositorio extends JpaRepository<ContatoPessoa, BigDecimal>
{
	@Query(value="select max(sequencia) from ContatoPessoa as c where pessoa = ?1")
	BigDecimal findBySequence(BigDecimal pessoa);
}
