package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucActvEcon;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.TabActvEcon;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.Atividade;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.MobiliarioAtividade;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.MobiliarioAtividadeRepositorio;


@Service
public class MobiliarioAtividadeServico {

	@Autowired
	RucActvEconServico rucActvEconServico; 
	
	@Autowired
	TabActvEconServico tabActvEconServico;
	
	@Autowired
	MobiliarioAtividadeRepositorio mobiliarioAtividadeDao;
	
	@Autowired
	AtividadeServico atividadeService;
	
/*	public List<MobiliarioAtividade> obMobiliarioAtividade(BigDecimal decCadastroGeral)
	{
		
		return null;
	}
*/	
	public void salvarMobiliarioAtividade(MobiliarioAtividade mobiliarioAtividade)
	{
		try {
			mobiliarioAtividadeDao.save(mobiliarioAtividade);
		} catch (Exception e) {
			System.out.println(e.getMessage());
			//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " MobiliarioAtividade [SalvarMobiliarioAtividade] - " + e.getCause().getMessage(), "E");
		}
		
	}
	
	public void apagarMobiliarioAtividade(BigDecimal decCadastrogeral)
	{
		try {
			mobiliarioAtividadeDao.deleteByCadastrogeral(decCadastrogeral);
		} catch (Exception e) {
			//Utilidade.geraArquivo(Calendar.getInstance().getTime() + " MobiliarioAtividade [ApagarMobiliarioAtividade] - " + e.getCause().getMessage(), "E");
		}
		
	}
	
	public void salvarMobiliarioAtividade(BigDecimal decCadastroGeral, Integer intIdRucGeneral)
	{
		List<RucActvEcon> lstRucActvEcon = rucActvEconServico.buscaCodigoRucGeneral(intIdRucGeneral);
		//List<TabActvEcon> lstTabActvEcon = tabActvEconService.buscaCodigoRucGeneral(intIdRucGeneral);
	
		for (Iterator<RucActvEcon> iterator = lstRucActvEcon.iterator(); iterator.hasNext();) 
		{
			RucActvEcon lista = (RucActvEcon) iterator.next();
			
			//Verifica se a atividade existe no cadastro
			Integer intAtividadeExiste = atividadeService.verificaAtividadeExiste(new BigDecimal(lista.getRae_tae_cod_actvd()));
			if (intAtividadeExiste == 0)
			{
				TabActvEcon tabActvEcon = tabActvEconServico.obtemTabActvEcon(intIdRucGeneral, lista.getRae_tae_cod_actvd());
				Atividade atividade = new Atividade();
				atividade.setDecAtividade(new BigDecimal(lista.getRae_tae_cod_actvd()));
				atividade.setDescricao(tabActvEcon.getTae_desc());
				atividade.setGraurisco(new BigDecimal("0"));
				atividade.setDescricaodetalhada(tabActvEcon.getTae_desc());
				atividade.setAgilizaobras("N");
				atividadeService.salvarAtividade(atividade);
			}
			
			MobiliarioAtividade mobiliarioAtividade = new MobiliarioAtividade(
													new BigDecimal("2"), 
													decCadastroGeral, 
													new BigDecimal(lista.getRae_tae_cod_actvd()), 
													(lista.getRae_calif_actv().equals("1")?"S":"N").toString(), 
													"S");
			salvarMobiliarioAtividade(mobiliarioAtividade);
		}
	}
	
	
	public void alterarMobiliarioAtividade(BigDecimal decCadastroGeral, Integer intIdRucGeneral)
	{
		List<RucActvEcon> lstRucActvEcon = rucActvEconServico.buscaCodigoRucGeneral(intIdRucGeneral);
		apagarMobiliarioAtividade(decCadastroGeral);
	
		for (Iterator<RucActvEcon> iterator = lstRucActvEcon.iterator(); iterator.hasNext();) 
		{
			RucActvEcon lista = (RucActvEcon) iterator.next();
			
			//Verifica se a atividade existe no cadastro
			Integer intAtividadeExiste = atividadeService.verificaAtividadeExiste(new BigDecimal(lista.getRae_tae_cod_actvd()));
			if (intAtividadeExiste == 0)
			{
				TabActvEcon tabActvEcon = tabActvEconServico.obtemTabActvEcon(intIdRucGeneral, lista.getRae_tae_cod_actvd());
				Atividade atividade = new Atividade();
				atividade.setDecAtividade(new BigDecimal(lista.getRae_tae_cod_actvd()));
				atividade.setDescricao(tabActvEcon.getTae_desc());
				atividade.setGraurisco(new BigDecimal("0"));
				atividade.setDescricaodetalhada(tabActvEcon.getTae_desc());
				atividade.setAgilizaobras("N");
				atividadeService.salvarAtividade(atividade);
			}
			
			MobiliarioAtividade mobiliarioAtividade = new MobiliarioAtividade(
													new BigDecimal("2"), 
													decCadastroGeral, 
													new BigDecimal(lista.getRae_tae_cod_actvd()), 
													(lista.getRae_calif_actv().equals("1")?"S":"N").toString(), 
													"S");
			salvarMobiliarioAtividade(mobiliarioAtividade);
		}
	}
}
