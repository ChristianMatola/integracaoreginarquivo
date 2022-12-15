package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.PessoaEndereco;

public interface PessoaEnderecoRepositorio extends JpaRepository<PessoaEndereco, BigDecimal>
{
	@Query(value="select coalesce(max(sequencia), 0) from aise.enderecopessoa where pessoa = ?1", nativeQuery=true)
	BigDecimal findEnderecosByPessoa(BigDecimal decPessoa);
	
	@Query(value="select e.* "
		  + " from aise.enderecopessoa as e "
		  + "where e.pessoa = ?1 and sequencia = (select max(sequencia) "
		  + "                                       from aise.enderecopessoa as x "
		  + "                                      where x.pessoa = e.pessoa)", nativeQuery=true)
    PessoaEndereco findByPessoaUltimaSequencia(BigDecimal  decPessoa);
	
	@Modifying
	@Transactional
	@Query(value="delete from aise.enderecopessoa where pessoa = ?", nativeQuery=true)
	void deleteByPessoa(BigDecimal decPessoa);
	
	
	
}
