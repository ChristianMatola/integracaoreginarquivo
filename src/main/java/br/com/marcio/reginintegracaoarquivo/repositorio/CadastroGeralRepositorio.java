package br.com.marcio.reginintegracaoarquivo.repositorio;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.modelo.elotech.CadastroGeral;


public interface CadastroGeralRepositorio extends JpaRepository<CadastroGeral, BigDecimal>
{
	@Query(value="select c.* " + 
			"from aise.tribcadastrogeral as c " + 
			"inner join aise.tribcadastroimobiliario as i on(i.tipocadastro = c.tipocadastro and i.cadastrogeral = c.cadastrogeral) " + 
			"where c.cadastrogeral = ?1 ", nativeQuery=true)
	CadastroGeral findCadastroGeralImobiliarioCodigo(BigDecimal decCadastrogeral);
	
	
	@Query(value="select c.* " + 
			"from aise.tribcadastrogeral as c " + 
			"inner join aise.tribcadastroimobiliario as i on(i.tipocadastro = c.tipocadastro and i.cadastrogeral = c.cadastrogeral) " + 
			"where i.matricula = ?1 ", nativeQuery=true)
	CadastroGeral findCadastroGeralImobiliarioMatricula(String strMatricula);
	
	
	@Query(value="select c.cadastrogeral, i.matricula, p.nome " + 
			"from aise.tribcadastrogeral as c " + 
			"inner join aise.tribcadastroimobiliario as i on(i.tipocadastro = c.tipocadastro and i.cadastrogeral = c.cadastrogeral) " +
			"inner join aise.pessoa as p on(p.pessoa = c.pessoa) " +
			"where c.cadastrogeral = ?1 ", nativeQuery=true)
	CadastroGeral findCadastroGeralDto(BigDecimal decCadastroGeral);
	
	/*----*/
	
	@Query(value="select nextval('aise.s26tribcadastrogeral')", nativeQuery=true)
	Integer findCadastroGeraisBySequencial();
	
	@Query(value="select nextval('aise.S_TRIBCADASTROGERAL_ID')", nativeQuery=true)
	Integer findCadastroGeraisSeqIdkey();	
	
	@Query(value="select count(*) "
			+ "     from aise.tribcadastrogeral inner join "
			+ "          aise.pessoa on(pessoa.pessoa = tribcadastrogeral.pessoa) "
			+ "    where trim(pessoa.cnpj_cpf) = ?1 "
			+ "      and tribcadastrogeral.tipocadastro = 2", nativeQuery=true)
	Integer findTotalCadastro(String strCnpj);
	
	
	@Query(value="select tribcadastrogeral.* "
			+ "     from aise.tribcadastrogeral inner join "
			+ "          aise.pessoa on(pessoa.pessoa = tribcadastrogeral.pessoa) "
			+ "    where trim(pessoa.cnpj_cpf) = ?1 "
			+ "      and tribcadastrogeral.tipocadastro = 2", nativeQuery=true)
	CadastroGeral findCadastroGeralCnpj(String strCnpj);
	
	@Query(value="select tribcadastrogeral.* "
			+ "     from aise.tribcadastrogeral inner join "
			+ "          aise.pessoa on(pessoa.pessoa = tribcadastrogeral.pessoa) "
			+ "    where trim(pessoa.cnpj_cpf) = ?1 "
			+ "      and tribcadastrogeral.tipocadastro = 2"
			+ "      and exclusaologica = ?2 ", nativeQuery=true)
	CadastroGeral findCadastroGeralCnpjExclusao(String strCnpj, String strExclusao);
	
	
	@Query(value="select a.* " 
	        +"        from aise.tribcadastrogeral as a "
	        +"  inner join aise.pessoa on(pessoa.pessoa = a.pessoa) "
	        +"  inner join aise.tribmobiliariosituacao as b on(b.tipocadastro = a.tipocadastro "
	        +"                                             and b.cadastrogeral = a.cadastrogeral "
	        +"                                             and b.atual = 'S' and b.situacaomobiliario <> 3) "
	        +" where trim(cnpj_cpf) = ?1", nativeQuery=true)
    CadastroGeral findCadastroGeralUnico(String strCnpj);
	
	@Query("select cad from CadastroGeral as cad where tipocadastro = 2 and cadastrogeral = ?1")
	CadastroGeral findByCadastroGeral(BigDecimal decIdCadastro);
	
	BigDecimal findCadastroGeraisByPessoa(BigDecimal pessoa);
	
	
	
	
}
