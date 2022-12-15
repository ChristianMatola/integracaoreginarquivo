package br.com.marcio.reginintegracaoarquivo.padrao.servico;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.marcio.reginintegracaoarquivo.padrao.modelo.RucActvEcon;
import br.com.marcio.reginintegracaoarquivo.padrao.modelo.elotech.MobiliarioCnae;
import br.com.marcio.reginintegracaoarquivo.padrao.repositorio.MobiliarioCnaeRepositorio;

@Service
public class MobiliarioCnaeServico {

	@Autowired
	private MobiliarioCnaeRepositorio mobiliarioCnaeDao;
	
	@Autowired
	private RucActvEconServico rucActvEconServico;
	
	@Autowired
	private CnaeServico cnaeService;
	
	public MobiliarioCnae salvarMobiliarioCnae(MobiliarioCnae mobiliarioCnae)
	{
		return mobiliarioCnaeDao.save(mobiliarioCnae);
	}
	
	public void salvarMobiliarioCnae(BigDecimal decCadastroGeral, Integer intIdRucGeneral) 
	{
		List<RucActvEcon> lstRucActvEcon = rucActvEconServico.buscaCodigoRucGeneral(intIdRucGeneral);
		for (Iterator<RucActvEcon> iterator = lstRucActvEcon.iterator(); iterator.hasNext();) 
		{
			RucActvEcon lista = (RucActvEcon) iterator.next();
			MobiliarioCnae mobiliarioCnae = new MobiliarioCnae(decCadastroGeral, 
					                                    cnaeService.obtemCnaeCodigo(lista.getRae_tae_cod_actvd().trim()).getCnae(), 
                                                        (lista.getRae_calif_actv().equals("1")?"S":"N").toString(), 
                                                        "S");
			salvarMobiliarioCnae(mobiliarioCnae);
		}
	}
}
