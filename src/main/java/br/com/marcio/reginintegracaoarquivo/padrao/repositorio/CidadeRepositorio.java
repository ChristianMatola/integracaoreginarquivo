package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Cidade;
public interface CidadeRepositorio extends JpaRepository<Cidade, BigDecimal>
{
	List<Cidade> findCidadeByStrDescricao(String strDescricao);
	Cidade findCidadeByDecCidade(BigDecimal decCidade);
}
