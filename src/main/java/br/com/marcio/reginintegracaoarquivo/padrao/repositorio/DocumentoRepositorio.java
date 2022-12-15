package br.com.marcio.reginintegracaoarquivo.padrao.repositorio;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Documento;


public interface DocumentoRepositorio extends JpaRepository<Documento, BigDecimal>
{
	@Query(value="select  td.* " + 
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
			"    and (td.codigovalidacao is not null or td.codigovalidacao <> '') " + 
			"    and td.tipodocumento = 8 " +
		    "    and tg.cadastrogeral = ?", nativeQuery=true) 
		    Documento obtemCadastroGeralAlvaraCodigo(BigDecimal codigo);
		
	
}
