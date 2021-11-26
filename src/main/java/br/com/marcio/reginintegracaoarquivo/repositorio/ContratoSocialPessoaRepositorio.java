package br.com.marcio.reginintegracaoarquivo.repositorio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.ContratoSocialPessoa;

public interface ContratoSocialPessoaRepositorio extends JpaRepository<ContratoSocialPessoa, BigDecimal> 
{
	@Query(value="select nextval('aise.s26tribcontratosocialpessoa')", nativeQuery=true)
	Integer findContratoSocialCodigoBySequencial();
	
	List<ContratoSocialPessoa> findContratoSociaoByCadastrogeral(BigDecimal cadastrogeral);
	
	@Query("select count(*) from ContratoSocialPessoa as c where tipocadastro = 2 and cadastrogeral = ?1 and pessoa = ?2")
	Integer findTotalCadastro(BigDecimal decCadastroGeral, BigDecimal decPessoa);
	

}
