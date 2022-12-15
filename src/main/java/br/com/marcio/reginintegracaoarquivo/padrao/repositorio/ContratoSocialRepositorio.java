package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ContratoSocial;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.ContratoSocialPessoa;

public interface ContratoSocialRepositorio extends JpaRepository<ContratoSocial, BigDecimal> {

	@Query(value="select max(tribcadastromobiliario_idkey) + 1 from aise.tribcontratosocial", nativeQuery=true)
	Integer obtemIdkeyCadastro();
	
	@Query(value="select cs.* "
			   + "  from aise.tribcontratosocial as cs "
			   + " where tipocadastro = 2 and cadastrogeral = ?1 "
			   + "   and cs.idkey = (select max(x.idkey) "
			   + "                     from aise.tribcontratosocial as x"
			   + "                    where x.tipocadastro = 2 and x.cadastrogeral = cs.cadastrogeral)", nativeQuery=true)
	ContratoSocial findContratoSocialCadastroGeral(BigDecimal idCadastroGeral);
	
	@Query(value="select nextval('aise.s26tribcontratosocialpessoa')", nativeQuery=true)
	Integer findContratoSocialCodigoBySequencial();
	
	@Query(value="select NEXTVAL('aise.S_TRIBCONTRATOSOCIAL_ID')", nativeQuery=true)
	BigDecimal findContratoSocialIdkey();
	
	List<ContratoSocialPessoa> findContratoSociaoByCadastrogeral(BigDecimal cadastrogeral);
	
	@Query("select count(*) from ContratoSocialPessoa as c where tipocadastro = 2 and cadastrogeral = ?1 and pessoa = ?2")
	Integer findTotalCadastro(BigDecimal decCadastroGeral, BigDecimal decPessoa);
	
	@Query("select cs from ContratoSocial as cs where tipocadastro = ?1 and cadastrogeral = ?2 and sequencia = ?3 ")
	ContratoSocial findContratoSocialSeq(BigDecimal idTipoCadastro, BigDecimal idCadastroGeral, BigDecimal idSequencial);
}
