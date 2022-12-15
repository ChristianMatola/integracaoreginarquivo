package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import javax.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ContratoSocialPessoa;

public interface ContratoSocialPessoaRepositorio extends JpaRepository<ContratoSocialPessoa, BigDecimal> 
{
	@Query(value="select nextval('aise.s26tribcontratosocialpessoa')", nativeQuery=true)
	Integer findContratoSocialCodigoBySequencial();
	
	List<ContratoSocialPessoa> findContratoSociaoByCadastrogeral(BigDecimal cadastrogeral);
	
	@Query("select count(*) from ContratoSocialPessoa as c where tipocadastro = 2 and cadastrogeral = ?1 and pessoa = ?2")
	Integer findTotalCadastro(BigDecimal decCadastroGeral, BigDecimal decPessoa);
	
	@Modifying
	@Transactional
	@Query(value="delete from aise.tribcontratosocialpessoa where tipocadastro = 2 and cadastrogeral = ?", nativeQuery=true)
	void deleteByCadastrogeral(BigDecimal cadastrogeral);

}
