package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.CadastroGeral;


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
			"where c.tipocadastro = 2 and c.cadastrogeral = ?1 ", nativeQuery=true)
	CadastroGeral findCadastroGeralDto(BigDecimal decCadastroGeral);
	
	@Query(value="select c.* " + 
			"from aise.tribcadastrogeral as c " +  
			"where c.tipocadastro = 2 and c.cadastrogeral = ?1", nativeQuery=true)
	CadastroGeral findCadastroGeralMobiliario(BigDecimal decCadastroGeral);
	
	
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
	
	@Query(value="select a.* " 
	        +"        from aise.tribcadastrogeral as a "
	        +"  inner join aise.pessoa on(pessoa.pessoa = a.pessoa) "
	        +"  inner join aise.tribmobiliariosituacao as b on(b.tipocadastro = a.tipocadastro "
	        +"                                             and b.cadastrogeral = a.cadastrogeral "
	        +"                                             and b.atual = 'S' and b.situacaomobiliario <> 3) "
	        +" where trim(cnpj_cpf) = ?1", nativeQuery=true)
    List<CadastroGeral> findCadastroGeralUnicoLista(String strCnpj);
	
	@Query("select cad from CadastroGeral as cad where tipocadastro = 2 and cadastrogeral = ?1")
	CadastroGeral findByCadastroGeral(BigDecimal decIdCadastro);
	
	BigDecimal findCadastroGeraisByPessoa(BigDecimal pessoa);
	

	@Query(value="select  tg.* " + 
			"  from aise.pessoa as pessoa      " + 
			"  inner join aise.tribcadastrogeral               as tg on(tg.pessoa = pessoa.pessoa) " + 
			"  left outer join aise.tribmobiliarioregimefiscal as regime on(regime.tipocadastro = tg.tipocadastro " + 
			"                                                           and regime.cadastrogeral = tg.cadastrogeral) " + 
			"  left outer join aise.tribcadastromobiliario        cadmob on(cadmob.tipocadastro = tg.tipocadastro and cadmob.cadastrogeral = tg.cadastrogeral) " + 
			"  left outer join aise.tribdocumento td ON (td.tipocadastro = tg.tipocadastro " + 
			"                                        AND td.cadastrogeral = tg.cadastrogeral) " + 
			"  inner join aise.tribmobiliariosituacao  as sitAtiv on(sitAtiv.tipocadastro = tg.tipocadastro and sitAtiv.cadastrogeral = tg.cadastrogeral) " + 
			"  where td.documento = (select max(documento) " +
			"                          from aise.tribdocumento as t " +
		    "                         where t.tipocadastro = tg.tipocadastro " +
		    "                           and t.cadastrogeral = tg.cadastrogeral) " + 
			"                           and sitAtiv.sequencia = (select max(sequencia) " +
			"                                                      from aise.tribmobiliariosituacao xx " + 
			"                                                     where xx.tipocadastro = tg.tipocadastro " + 
			"                                                       and xx.cadastrogeral = tg.cadastrogeral) " + 
			"    and tg.tipocadastro = 2   " + 
			"    and sitAtiv.situacaomobiliario = 1 " + 
			"    and td.tipodocumento = 8 " + 
			"    and (td.codigovalidacao is not null or td.codigovalidacao <> '') " +
		    "    and tg.cadastrogeral = ?", nativeQuery=true) 
		    CadastroGeral obtemCadastroGeralAlvaraCodigo(BigDecimal codigo);
	
	@Query(value="select  tg.* " + 
			"  from aise.pessoa as pessoa      " + 
			"  inner join aise.tribcadastrogeral               as tg on(tg.pessoa = pessoa.pessoa) " + 
			"  left outer join aise.tribmobiliarioregimefiscal as regime on(regime.tipocadastro = tg.tipocadastro " + 
			"                                                           and regime.cadastrogeral = tg.cadastrogeral) " + 
			"  left outer join aise.tribcadastromobiliario        cadmob on(cadmob.tipocadastro = tg.tipocadastro and cadmob.cadastrogeral = tg.cadastrogeral) " + 
			"  left outer join aise.tribdocumento td ON (td.tipocadastro = tg.tipocadastro " + 
			"                                        AND td.cadastrogeral = tg.cadastrogeral) " + 
			"  inner join aise.tribmobiliariosituacao  as sitAtiv on(sitAtiv.tipocadastro = tg.tipocadastro and sitAtiv.cadastrogeral = tg.cadastrogeral) " + 
			"  where td.documento = (select max(documento) " +
			"                          from aise.tribdocumento as t " +
			"                         where t.tipocadastro = tg.tipocadastro " +
			"                           and t.cadastrogeral = tg.cadastrogeral) " + 
			"                           and sitAtiv.sequencia = (select max(sequencia) " +
			"                                                      from aise.tribmobiliariosituacao xx " + 
			"                                                     where xx.tipocadastro = tg.tipocadastro " + 
			"                                                       and xx.cadastrogeral = tg.cadastrogeral) " + 
			"    and tg.tipocadastro = 2   " + 
			"    and sitAtiv.situacaomobiliario = 1 " + 
			"    and td.tipodocumento = 8 " + 
			"    and (td.codigovalidacao is not null or td.codigovalidacao <> '') " +
			"    and pessoa.cnpj_cpf = ? ", nativeQuery=true) 
	List<CadastroGeral> obtemCadastroGeralAlvaraCnpj(String strCnpj);
	@Query(value="select  tg.* " + 
			"  from aise.pessoa as pessoa      " + 
			"  inner join aise.tribcadastrogeral               as tg on(tg.pessoa = pessoa.pessoa) " + 
			"  left outer join aise.tribmobiliarioregimefiscal as regime on(regime.tipocadastro = tg.tipocadastro " + 
			"                                                           and regime.cadastrogeral = tg.cadastrogeral) " + 
			"  left outer join aise.tribcadastromobiliario        cadmob on(cadmob.tipocadastro = tg.tipocadastro and cadmob.cadastrogeral = tg.cadastrogeral) " + 
			"  left outer join aise.tribdocumento td ON (td.tipocadastro = tg.tipocadastro " + 
			"                                        AND td.cadastrogeral = tg.cadastrogeral) " + 
			"  inner join aise.tribmobiliariosituacao  as sitAtiv on(sitAtiv.tipocadastro = tg.tipocadastro and sitAtiv.cadastrogeral = tg.cadastrogeral) " + 
			"  where td.documento = (select max(documento) " +
			"                          from aise.tribdocumento as t " +
			"                         where t.tipocadastro = tg.tipocadastro " +
			"                           and t.cadastrogeral = tg.cadastrogeral) " + 
			"                           and sitAtiv.sequencia = (select max(sequencia) " +
			"                                                      from aise.tribmobiliariosituacao xx " + 
			"                                                     where xx.tipocadastro = tg.tipocadastro " + 
			"                                                       and xx.cadastrogeral = tg.cadastrogeral) " + 
			"    and tg.tipocadastro = 2   " + 
			"    and sitAtiv.situacaomobiliario = 1 " + 
			"    and td.tipodocumento = 8 " + 
			"    and (td.codigovalidacao is not null or td.codigovalidacao <> '') " +
			"    and td.codigovalidacao = ? ", nativeQuery=true) 
	List<CadastroGeral> obtemCadastroGeralAlvaraAutenticacao(String strAutenticacao);
	
	
	
}
